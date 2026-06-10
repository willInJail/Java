class A {
    public static void method() {
        System.out.println("Статический метод класса A");
    }
}

class B extends A {
    // Если раскомментировать будет ошибка - аннотация @Override здесь недопустима
    // @Override 
    public static void method() {
        System.out.println("Статический метод класса B");
    }
}

public class Main {
    public static void main(String[] args) {
        A obj = new B();

        // Практика #1: Вызовется метод класса A, а не B
        obj.method();
    }
}