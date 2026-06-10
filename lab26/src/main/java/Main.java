class Outer {
    private String outerPrivate = "внешний private";

    public class PublicInner {
        private String innerPrivate = "внутренний private";

        void testOuterAccess() {
            // практика 2 внутренний видит private поля внешнего
            System.out.println(outerPrivate);
        }
    }

    private class PrivateInner {}

    void testInnerAccess() {
        PublicInner inner = new PublicInner();
        // практика 3 внешний видит private поля внутреннего
        inner.innerPrivate = "изменено из outer";
    }
}

public class Main {
    public static void main(String[] args) {
        Outer.PublicInner pub = new Outer().new PublicInner();
        pub.testOuterAccess();

        // если раскомментировать строку ниже то будет ошибка компиляции класс private
        // Outer.PrivateInner priv = new Outer().new PrivateInner(); 

        System.out.println("код выполнен если раскомментировать строку с privateinner будет ошибка компиляции");
    }
}