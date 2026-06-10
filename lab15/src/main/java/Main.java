class A {
    // Нестатический блок инициализации 1
    {
        System.out.println("logic (1) id= " + this.id);
    }

    // Статический блок инициализации
    static {
        System.out.println("static logic");
    }

    // Поле класса с начальной инициализацией
    private int id = 1;

    // Конструктор
    public A(int id) {
        this.id = id;
        System.out.println("ctor id= " + id);
    }

    // Нестатический блок инициализации 2
    {
        System.out.println("logic (2) id= " + id);
    }
}

public class Main {
    public static void main(String[] args) {
        new A(100);
    }
}

/*
ВЫВОД:
static logic
logic (1) id= 0
logic (2) id= 1
ctor id= 100

ПОЧЕМУ ТАКОЙ ВЫВОД:
1. static logic: Статический блок выполняется один раз при загрузке класса, раньше всего остального.
2. logic (1) id= 0: При создании объекта сначала идут нестатические блоки. В первом блоке поле id еще не успело получить значение 1, поэтому выводится значение по умолчанию (0).
3. logic (2) id= 1: Ко второму блоку поле id уже было инициализировано значением 1 (private int id = 1).
4. ctor id= 100: Конструктор выполняется последним, переписывая id на 100.
*/