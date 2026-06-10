interface Interface1 {
    void run();
}

interface Interface2 {
    void stop();
}

// класс определяет не все методы поэтому он abstract
abstract class PartialClass implements Interface1, Interface2 {
    public void run() {
        System.out.println("метод run выполнен");
    }
    // метод stop не определен класс должен быть абстрактным
}

public class Main {
    // практика 4 private интерфейс внутри класса
    private interface PrivateInterface {}

    public static void main(String[] args) {
        System.out.println("код скомпилирован успешно");
    }
}