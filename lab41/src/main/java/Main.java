import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // указываем путь к файлу для чтения данных
        File file = new File("input.txt");

        /* практика 1 чтение данных из текстового файла с помощью класса scanner
           конструкция try-with-resources автоматически закроет сканер и файл */
        try (Scanner scanner = new Scanner(file)) {
            
            /* метод hasNextLine проверяет осталось ли в текстовом файле 
               хотя бы одна непрочитанная строка данных */
            while (scanner.hasNextLine()) {
                // метод nextLine считывает всю строку целиком до символа переноса
                String line = scanner.nextLine();
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            /* блок перехватит ошибку если указанный текстовый файл 
               не будет найден по заданному пути на диске */
            System.out.println("ошибка текстовый файл не найден " + e.getMessage());
        }
    }
}