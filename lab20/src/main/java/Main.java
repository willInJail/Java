class A {
    int a1;
    public int a2;
    protected int a3;
    private int a4; // Видно только в классе A

    void method1() { System.out.println("A: default"); }
    public void method2() { System.out.println("A: public"); }
    protected void method3() { System.out.println("A: protected"); }
    private void method4() { System.out.println("A: private"); }
}

class B extends A {
    @Override
    public void method2() {
        System.out.println("B: public");
    }

    void testAccess() {
        // Практика #1: this и super
        this.method2();   // Вызов метода класса B
        super.method2();  // Вызов метода класса A

        // Практика #2: Проверка доступа в подклассе
        this.a1 = 10;     // Default: доступно (в одном пакете)
        this.a2 = 20;     // Public: доступно везде
        this.a3 = 30;     // Protected: доступно в наследнике
        // this.a4 = 40;  // Ошибка: private скрыт

        method1();        // Default: доступно (в одном пакете)
        method3();        // Protected: доступно в наследнике
        // method4();     // Ошибка: private скрыт
    }
}

class C extends B {
    void testChildAccess() {
        // Доступ по цепочке наследования
        this.a2 = 100;    // Public доступен
        this.a3 = 200;    // Protected доступен

        this.method2();   // Вызов метода из B (ближайший в цепочке)
        super.method2();  // Вызов метода из родителя B
    }
}

public class Main {
    public static void main(String[] args) {
        B objB = new B();
        objB.testAccess();
    }
}