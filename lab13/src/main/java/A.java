public class A {
    public static int a = 1;
    public static int b;

    public static void printVars() {
        System.out.println(a);
        System.out.println(b);
    }

    public static void callInside() {
        // Вариант 3: вызов напрямую внутри того же класса
        printVars();
    }
}

class Test {
    public static void main(String[] args) {
        // Вариант 1: через имя класса (рекомендуемый способ)
        A.printVars();

        // Вариант 2: через экземпляр объекта (работает, но считается плохим тоном)
        A obj = new A();
        obj.printVars();
    }
}