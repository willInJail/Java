// практика 1 создание собственного исключения с тремя конструкторами
class MyFirstException extends Exception {

    // 1 конструктор без параметров
    public MyFirstException() {
        super();
    }

    // 2 конструктор с текстовым сообщением об ошибке
    public MyFirstException(String message) {
        super(message);
    }

    // 3 конструктор с сообщением и причиной в виде другого исключения
    public MyFirstException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            // проверка работы собственного исключения
            throw new MyFirstException("работает наше кастомное исключение");
        } catch (MyFirstException e) {
            System.out.println("перехвачено " + e.getMessage());
        }
    }
}