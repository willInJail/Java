interface MyInterface {
    // практика 1 вложенный класс в интерфейсе всегда статический по умолчанию
    class NestedClass {
        public void func() {
            System.out.println("метод вложенного класса внутри интерфейса");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // практика 1 способ вызова метода такого класса без создания объекта интерфейса
        MyInterface.NestedClass nested = new MyInterface.NestedClass();
        nested.func();
    }
}