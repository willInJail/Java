import java.io.*;
import java.util.*;

public class Huffman {

    /* внутренний класс для узла дерева Хаффмана
       реализует интерфейс comparable для работы с очередью с приоритетом 
       символы хранятся в формате int от 0 до 255 для корректной работы с бинарниками */
    static class Node implements Comparable<Node> {
        int symbol;
        int freq;
        Node left, right;

        Node(int symbol, int freq) {
            this.symbol = symbol;
            this.freq = freq;
        }

        Node(int freq, Node left, Node right) {
            this.symbol = -1; // маркер внутреннего узла дерева
            this.freq = freq;
            this.left = left;
            this.right = right;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }

        @Override
        public int compareTo(Node o) {
            return Integer.compare(this.freq, o.freq);
        }
    }

    public static void main(String[] args) {
        // проверка наличия нужных аргументов командной строки
        if (args.length != 3) {
            System.out.println("Использование: java Huffman <encode|decode> <input_file> <output_file>");
            return;
        }

        String mode = args[0];
        String inputFile = args[1];
        String outputFile = args[2];

        try {
            if (mode.equals("encode")) {
                encode(inputFile, outputFile);
                System.out.println("Файл успешно закодирован: " + outputFile);
            } else if (mode.equals("decode")) {
                decode(inputFile, outputFile);
                System.out.println("Файл успешно декодирован: " + outputFile);
            } else {
                System.out.println("Неизвестный режим. Используйте 'encode' или 'decode'.");
            }
        } catch (Exception e) {
            System.err.println("Ошибка при обработке файла: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /* основной метод сжатия данных
       читает файл считает частоты строит дерево и упаковывает биты в выходной поток */
    private static void encode(String inputFile, String outputFile) throws IOException {
        File file = new File(inputFile);
        byte[] fileData = new byte[(int) file.length()];

        try (FileInputStream fis = new FileInputStream(file)) {
            fis.read(fileData);
        }

        // подсчет частоты каждого байта
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (byte b : fileData) {
            int unsignedByte = b & 0xFF;
            freqMap.put(unsignedByte, freqMap.getOrDefault(unsignedByte, 0) + 1);
        }

        Node root = buildTree(freqMap);
        Map<Integer, String> huffmanCodes = new HashMap<>();
        generateCodes(root, "", huffmanCodes);

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(outputFile))) {
            // запись размера словаря
            dos.writeInt(freqMap.size());

            // запись самого словаря байт и частота
            for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
                dos.writeByte(entry.getKey());
                dos.writeInt(entry.getValue());
            }

            // запись исходной длины файла для правильной остановки при декодировании
            dos.writeLong(fileData.length);

            /* упаковка строки бит в реальные байты по 8 штук
               чтобы файл действительно сжимался а не состоял из символов '0' и '1' */
            int currentByte = 0;
            int numBits = 0;

            for (byte b : fileData) {
                String code = huffmanCodes.get(b & 0xFF);
                for (char c : code.toCharArray()) {
                    int bit = c == '1' ? 1 : 0;
                    currentByte = (currentByte << 1) | bit;
                    numBits++;

                    // если накопили 8 бит скидываем в поток
                    if (numBits == 8) {
                        dos.writeByte(currentByte);
                        currentByte = 0;
                        numBits = 0;
                    }
                }
            }

            // запись оставшихся бит с выравниванием нулями в конце
            if (numBits > 0) {
                currentByte <<= (8 - numBits);
                dos.writeByte(currentByte);
            }
        }
    }

    /* основной метод восстановления данных
       читает заголовок восстанавливает дерево и идет по битам до конца исходного размера */
    private static void decode(String inputFile, String outputFile) throws IOException {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(inputFile));
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            int dictSize = dis.readInt();
            Map<Integer, Integer> freqMap = new HashMap<>();

            // чтение словаря из заголовка
            for (int i = 0; i < dictSize; i++) {
                int symbol = dis.readByte() & 0xFF;
                int freq = dis.readInt();
                freqMap.put(symbol, freq);
            }

            long originalLength = dis.readLong();
            Node root = buildTree(freqMap);
            Node current = root;
            long decodedCount = 0;

            /* побитовое чтение сжатых данных
               идем по дереву вниз пока не встретим лист со значением */
            while (decodedCount < originalLength) {
                int b = dis.readUnsignedByte();
                for (int i = 7; i >= 0; i--) {
                    int bit = (b >> i) & 1;

                    if (bit == 0) current = current.left;
                    else current = current.right;

                    if (current.isLeaf()) {
                        fos.write(current.symbol);
                        decodedCount++;
                        current = root; // возврат в корень для следующего символа
                        if (decodedCount == originalLength) break;
                    }
                }
            }
        }
    }

    // метод для построения дерева хаффмана с помощью очереди с приоритетом
    private static Node buildTree(Map<Integer, Integer> freqMap) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        // если файл состоит только из одинаковых символов
        if (pq.size() == 1) {
            pq.add(new Node(-1, 1));
        }

        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();
            Node parent = new Node(left.freq + right.freq, left, right);
            pq.add(parent);
    }

        return pq.poll();
    }

    /* рекурсивный обход дерева для генерации строковых кодов нулей и единиц
       код идет налево добавляет 0 идет направо добавляет 1 */
    private static void generateCodes(Node node, String code, Map<Integer, String> huffmanCodes) {
        if (node == null) return;
        if (node.isLeaf()) {
            huffmanCodes.put(node.symbol, code);
        }
        generateCodes(node.left, code + "0", huffmanCodes);
        generateCodes(node.right, code + "1", huffmanCodes);
    }
}