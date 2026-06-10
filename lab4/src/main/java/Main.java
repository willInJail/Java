/**
 * класс для демонстрации использования javadoc
 * @author student
 * @version 1.0
 */
public class Main {

    /**
     * точка входа в программу
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        /*
         * вызов метода для приветствия
         * метод демонстрирует использование документации
         */
        sayHello("мир");
    }

    /**
     * выводит приветственное сообщение в консоль
     * @param name имя пользователя
     * @return возвращает строку приветствия
     * @see <a href="https://docs.oracle.com/en/java/javase/17/docs/specs/javadoc/javadoc-tool.html">документация javadoc</a>
     */
    public static String sayHello(String name) {
        String greeting = "привет, " + name;
        System.out.println(greeting);
        return greeting;
    }
}