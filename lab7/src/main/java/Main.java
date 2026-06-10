public class Main {
    public static void main(String[] args) {
        int a = 1;

        //конструкция ? : (тернарный оператор)
        int i = (a == 1) ? 1 : (a == 2) ? 2 : 3;

        System.out.println("результат: " + i);
    }
}