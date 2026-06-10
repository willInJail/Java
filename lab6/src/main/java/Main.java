public class Main {
    public static void main(String[] args) {
        // практика 1: методы decode
        Integer d1 = Integer.decode("12");
        Integer d2 = Integer.decode("0x12");
        Integer d3 = Integer.decode("#12");
        System.out.println("практика 1: " + d1 + ", " + d2 + ", " + d3);

        // практика 2: создание экземпляров boolean
        Boolean bool1 = Boolean.valueOf(true);
        Boolean bool2 = Boolean.valueOf("true");
        Boolean bool3 = Boolean.parseBoolean("true");
        System.out.println("практика 2: " + bool1 + ", " + bool2 + ", " + bool3);

        // практика 3: NullPointerException при распаковке
        Integer n = null;
        try {
            int unboxed = n;
        } catch (NullPointerException e) {
            System.out.println("практика 3: исключение поймано");
        }

        // практика 4: кэширование целочисленных значений
        int i1 = 128;
        Integer a1 = i1;
        Integer b1 = i1;
        System.out.println("a1==i1 " + (a1 == i1));
        System.out.println("b1==i1 " + (b1 == i1));
        System.out.println("a1==b1 " + (a1 == b1));
        System.out.println("a1.equals(i1) -> " + a1.equals(i1));
        System.out.println("b1.equals(i1) -> " + b1.equals(i1));
        System.out.println("a1.equals(b1) -> " + a1.equals(b1));

        int i2 = 127;
        Integer a2 = i2;
        Integer b2 = i2;
        System.out.println("a2==i2 " + (a2 == i2));
        System.out.println("b2==i2 " + (b2 == i2));
        System.out.println("a2==b2 " + (a2 == b2));
        System.out.println("a2.equals(i2) -> " + a2.equals(i2));
        System.out.println("b2.equals(i2) -> " + b2.equals(i2));
        System.out.println("a2.equals(b2) -> " + a2.equals(b2));

        // integercache: хранит объекты integer от -128 до 127 для экономии памяти, 128 уже не хранит
    }
}