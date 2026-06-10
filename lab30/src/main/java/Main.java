interface FirstInterface {
    // практика 1 дефолтный неабстрактный метод
    default void hello() {
        System.out.println("привет из первого интерфейса");
    }

    // практика 1 статический метод
    static void staticMethod() {
        System.out.println("статический метод интерфейса");
    }
}

interface SecondInterface {
    // дефолтный метод с таким же именем для практики 2
    default void hello() {
        System.out.println("привет из второго интерфейса");
    }
}

// практика 1 и 2 класс реализует два интерфейса с одинаковыми методами
class MyClass implements FirstInterface, SecondInterface {

    // решение практики 2 нужно обязательно переопределить конфликтующий метод
    @Override
    public void hello() {
        // можно выбрать метод конкретного интерфейса через super
        FirstInterface.super.hello();
    }
}

public class Main {
    public static void main(String[] args) {
        MyClass obj = new MyClass();

        // практика 1 вызов дефолтного метода через объект класса
        obj.hello();

        // практика 1 вызов статического метода строго по имени интерфейса
        FirstInterface.staticMethod();
    }
}