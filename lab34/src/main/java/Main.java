public class Main {
    public static void main(String[] args) {
        // практика 2 обработка arithmeticexception
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("поймали деление на ноль");
        }

        // практика 2 обработка arrayindexoutofboundsexception
        try {
            int[] array = new int[2];
            int value = array[5];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("поймали выход за границы массива");
        }

        // практика 2 обработка illegalargumentexception
        try {
            throw new IllegalArgumentException("неверный аргумент");
        } catch (IllegalArgumentException e) {
            System.out.println("поймали неверный аргумент метода");
        }

        // практика 2 обработка classcastexception
        try {
            Object obj = "строка";
            Integer num = (Integer) obj;
        } catch (ClassCastException e) {
            System.out.println("поймали неверное приведение типов");
        }

        // практика 2 обработка nullpointerexception
        try {
            String str = null;
            str.length();
        } catch (NullPointerException e) {
            System.out.println("поймали обращение к null объекту");
        }
    }
}