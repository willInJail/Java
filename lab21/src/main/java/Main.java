// === Практика #1 ===
class Parent {
    public final void finalMethod() {}
}

// === Практика #2 ===
final class FinalClass {}

public class Main {
    public static void main(String[] args) {

        // ОШИБКА: Попытка переопределить final-метод через анонимный класс
        /*
        Parent p = new Parent() {
            @Override
            public void finalMethod() {}
        };
        */

        // ОШИБКА: Попытка наследоваться от final-класса через анонимный класс
        /*
        FinalClass fc = new FinalClass() {};
        */

        System.out.println("Раскомментируйте блоки выше, чтобы увидеть ошибки компиляции.");
    }
}