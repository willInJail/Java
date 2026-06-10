class SuperClass {
    // переопределяемый метод
    public void display() {
        System.out.println("метод суперкласса");
    }

    // методы для перегрузки
    public void print(int i) {
        System.out.println("число: " + i);
    }

    public void print(String s) {
        System.out.println("строка: " + s);
    }
}

class SubClass extends SuperClass {
    // переопределение (override)
    @Override
    public void display() {
        System.out.println("метод подкласса");
    }
}

public class Main {
    public static void main(String[] args) {
        SuperClass obj = new SubClass();
        obj.display(); // выведет "метод подкласса"

        SuperClass overloadObj = new SuperClass();
        overloadObj.print(10);    // вызов первой версии
        overloadObj.print("hi"); // вызов второй версии
    }
}