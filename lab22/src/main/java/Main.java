// === Классы для Практики #1 и #2 ===
class A {
    int a = 10;

    A() {
        System.out.println("Конструктор суперкласса A");
    }

    void method() {
        System.out.println("Метод класса A");
    }
}

class B extends A {
    // Переменная 'a' и метод 'method()' здесь намеренно не определены
}

class C extends B {
    int a = 20;

    C() {
        super(); // 1. Вызов конструктора суперкласса (Практика #1)
    }

    @Override
    void method() {
        // === Практика #1 ===
        int parentA = super.a; // 2. Доступ к полю суперкласса
        super.method();        // 3. Доступ к методу суперкласса

        // === Практика #2 ===
        // ОТВЕТ: Произойдет успешный вызов поля 'a' и метода 'method()' из класса A.
        // Так как класс B наследует всё от A, а класс C наследует от B, компилятор
        // поднимется по цепочке наследования выше класса B и найдет их в классе A.
        System.out.println("Успешно взяли a из класса A через super: " + parentA);
    }
}

// === Класс для Практики #3 ===
class AdvancedA {
    int a;
    int b;
    int c;
    int z;

    // Переписываем конструкторы через цепочку вызовов this()
    public AdvancedA() {
        this.z = 1;
    }

    public AdvancedA(int a) {
        this(); // Вызывает AdvancedA(), где z = 1
        this.a = a;
    }

    public AdvancedA(int a, int b) {
        this(a); // Вызывает AdvancedA(int a)
        this.b = b;
    }

    public AdvancedA(int a, int b, int c) {
        this(a, b); // Вызывает AdvancedA(int a, int b)
        this.c = c;
    }
}

public class Main {
    public static void main(String[] args) {
        // Тест Практики #1 и #2
        C objC = new C();
        objC.method();

        // Тест Практики #3
        AdvancedA objA = new AdvancedA(5, 10, 15);
    }
}