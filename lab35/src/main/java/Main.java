public class Main {
    public static void main(String[] args) {
        // практика 1 первое исключение будет перехвачено и программа пойдет дальше
        try {
            int divideByZero = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("первое исключение перехвачено программа продолжает работу");
        }

        // практика 1 второе исключение не перехватывается и уронит приложение, если раскомментировать строку 12
        String str = null;
        //str.length();

        System.out.println("этот текст не выведется если раскомментировать строку 12");
    }
}