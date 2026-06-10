public class Main {

    public static void main(String[] args) {
        // практика 1: работа с операторами
        int a = 10, b = 3;
        int res;

        res = a + b; // арифметические
        res = a - b;
        res = a * b;
        res = a / b;
        res = a % b;
        //префиксы постфиксы
        res = a++;
        res = ++a;
        res = b--;
        res = --b;

        boolean logic = (a > b) && (a != 0); // логические и сравнения
        logic = (a == b) || (a < 100);

        String s1 = "привет";
        String s2 = "мир";
        String concat = s1 + " " + s2; // конкатенация строк
        s1 += "!"; // присваивание с конкатенацией

        int tern = (a > b) ? a : b; // тернарный оператор

        // практика 2: использование instanceof
        String str = "тест";
        Object obj = str;

        boolean check1 = str instanceof String; // true
        boolean check2 = obj instanceof Object; // true
        boolean check3 = (null instanceof String); // всегда false для null

        System.out.println("практика 1: " + concat + ", " + s1);
        System.out.println("практика 2: " + check1 + ", " + check2 + ", " + check3);
    }
}