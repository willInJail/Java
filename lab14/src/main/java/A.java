public class A {
    public final int a1 = 10;
    public final int a2;
    public final int a3;

    {
        a2 = 20; // Инициализация через блок
    }

    public A(int value) {
        a3 = value; // Инициализация через конструктор
    }

    public static void main(String[] args) {
        A obj = new A(30);

        System.out.println("a1 = " + obj.a1); // Вывод: 10
        System.out.println("a2 = " + obj.a2); // Вывод: 20
        System.out.println("a3 = " + obj.a3); // Вывод: 30
    }
}