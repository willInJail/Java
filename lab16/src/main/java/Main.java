class A {
    // Перегруженный метод для Integer
    public void printNum(Integer i) {
        System.out.printf("Integer = %d%n", i);
    }

    // Перегруженный метод для примитивного типа int
    public void printNum(int i) {
        System.out.printf("int = %d%n", i);
    }

    // Перегруженный метод для Float
    public void printNum(Float f) {
        System.out.printf("Float = %.4f%n", f);
    }

    // Метод для общего типа Number (вызывается, если более точные типы не найдены)
    public void printNum(Number n) {
        System.out.println("Number=" + n);
    }
}

public class Main {
    public static void main(String[] args) {
        A a = new A();
        // Создаем массив чисел, где типы будут приведены к базовому классу Number
        Number[] num = {1, 11, 1.11f, 11.11};

        // Цикл (1): здесь для компилятора тип аргумента всегда Number,
        // поэтому всегда выбирается метод printNum(Number n)
        for (Number n : num) {
            a.printNum(n);
        }

        // (2): здесь компилятор видит точные типы литералов или объектов,
        // поэтому выбирает наиболее специфичную версию метода для каждого случая
        a.printNum(Integer.valueOf(1));
        a.printNum(11);
        a.printNum(1.11f);
        a.printNum(11.11);
    }
}