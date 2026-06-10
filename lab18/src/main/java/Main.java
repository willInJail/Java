public class Main {

    // Метод принимает переменное число параметров типа int
    public static void printData(int... numbers) {
        System.out.print("Метод с int... (количество: " + numbers.length + "): ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Перегруженный метод: принимает один обязательный String и переменное число int
    public static void printData(String label, int... numbers) {
        System.out.print("Метод с String и int... (" + label + "): ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Перегруженный метод: принимает переменное число параметров типа String
    public static void printData(String... strings) {
        System.out.print("Метод с String... (количество: " + strings.length + "): ");
        for (String str : strings) {
            System.out.print(str + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Вызов первого метода (int...)
        printData(1, 2, 3, 4);

        // Вызов второго метода (String, int...)
        printData("Результаты", 10, 20);

        // Вызов третьего метода (String...)
        printData("Java", "Lab", "Varargs");

    }
}