public class Main {
    public static void main(String[] args) {
        // Практика 1
        byte b = 1;
        short s = 2;
        int i = 3;
        long l = 4L;
        float f = 1.1f;
        double d = 2.2;
        char ch = 'A';
        boolean bool = true;
        Byte bObj = null;
        Short sObj = null;
        Integer iObj = null;
        Long lObj = null;
        Float fObj = null;
        Double dObj = null;
        Character cObj = null;
        Boolean boolObj = null;
        System.out.println("Практика 1: " + b + ", " + s + ", " + i + ", " + l + ", " + f + ", " + d + ", " + ch + ", " + bool);
        System.out.println("Практика 1 (null): " + bObj + ", " + sObj + ", " + iObj + ", " + lObj + ", " + fObj + ", " + dObj + ", " + cObj + ", " + boolObj);

        // Практика 2
        String name = "\u0424\u0451\u0434\u043e\u0440";
        System.out.println("Практика 2: " + name);

        // Практика 3
        int a = 1;
        {
            int b_val = 2;
        }
        System.out.println("Практика 3: Ошибка компиляции, переменная b вне области видимости");

        // Практика 4
        String s1 = "Число: " + 10;
        String s2 = "Булево: " + true;
        System.out.println("Практика 4: " + s1 + ", " + s2);

        // Практика 5
        int iVal = 10;
        double dVal = 5.5;
        double res = iVal + dVal;
        System.out.println("Практика 5: " + res);

        // Практика 6
        int large = 130;
        byte small = (byte) large;
        System.out.println("Практика 6: " + small);

        // Практика 7
        int a7 = 120;
        byte c = (byte)(a7 + 10);
        byte d7 = (byte)(a7 + 1);
        System.out.println("Практика 7: c=" + c + ", d=" + d7);

        // Практика 8
        var message = "Пример var";
        var number = 100;
        System.out.println("Практика 8: " + message + ", " + number);
    }
}