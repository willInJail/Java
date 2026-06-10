
public class AccessDemo {

    private int privateField = 1;       // Доступен только в этом классе
    int defaultField = 2;               // Доступен в пределах пакета
    protected int protectedField = 3;   // Доступен в пакете и подклассах
    public int publicField = 4;         // Доступен везде

    public static void main(String[] args) {
        AccessDemo obj = new AccessDemo();

        // Все поля доступны внутри этого же класса
        System.out.println("private: " + obj.privateField);
        System.out.println("default: " + obj.defaultField);
        System.out.println("protected: " + obj.protectedField);
        System.out.println("public: " + obj.publicField);
    }
}

/**
 * Вспомогательный класс в том же пакете
 */
class SamePackageClass {
    void testAccess() {
        AccessDemo obj = new AccessDemo();
        // obj.privateField; // ОШИБКА: private недоступен
        System.out.println(obj.defaultField);   // Доступен (по умолчанию)
        System.out.println(obj.protectedField); // Доступен (в том же пакете)
        System.out.println(obj.publicField);    // Доступен (public)
    }
}