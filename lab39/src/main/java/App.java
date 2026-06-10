public class App {


    /* статический блок инициализации выполняется при первой загрузке класса
       до вызова метода main здесь упадет ошибка ExceptionInInitializerError
       из за неверного формата строки в NumberFormatException, если раскомментировать следующий код */

    /*
    final static int START_COUNTER;
    static {
        START_COUNTER = Integer.parseInt("Y-");
    }
    */
    public static void main(String[] args) {
        // этот метод никогда не выполнится и строка не выведется в консоль
        System.out.println("Hello");
    }
}