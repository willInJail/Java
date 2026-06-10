import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

// практика 4 собственный ресурс реализующий autocloseable для демонстрации
class MyResource implements AutoCloseable {
    // метод close вызывается автоматически в конструкции try с ресурсами
    @Override
    public void close() throws Exception {
        System.out.println("ресурс автоматически закрыт");
    }
}

public class Main {
    public static void main(String[] args) {
        byte[] inputData = {74, 97, 118, 97}; // байты для слова java

        // практика 1 использование bytearrayinputstream и метода read
        try (ByteArrayInputStream in = new ByteArrayInputStream(inputData)) {
            int data;
            /* метод read читает по одному байту за раз и возвращает -1 
               когда поток данных полностью закончился */
            while ((data = in.read()) != -1) {
                System.out.print((char) data);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("ошибка чтения");
        }

        // практика 2 использование bytearrayoutputstream и метода write
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            // метод write принимает int но записывает только младший байт
            out.write(74);  // символ j
            out.write(97);  // символ a
            out.write(118); // символ v
            out.write(97);  // символ a

            System.out.println("записано в поток " + out.toString());
        } catch (IOException e) {
            System.out.println("ошибка записи");
        }

        // практика 4 демонстрация работы интерфейса autocloseable
        try (MyResource res = new MyResource()) {
            System.out.println("работаем с кастомным ресурсом внутри try");
        } catch (Exception e) {
            System.out.println("ошибка ресурса");
        }
    }
}