public class Main {
    public static void main(String[] args) {
        // практика 1: бесконечные циклы с выходом по счетчику
        int count1 = 0;
        while (true) {
            count1++;
            if (count1 >= 5) break; // без этого условия цикл не остановится. Добавил, чтобы можно было запустить код.
        }

        int count2 = 0;
        do {
            count2++;
            if (count2 >= 5) break; // без этого условия цикл не остановится. Добавил, чтобы можно было запустить код.
        } while (true);

        // практика 2: использование break и continue
        System.out.print("цикл с break и continue: ");
        for (int i = 0; i < 10; i++) {
            if (i == 2) {
                continue;
            }
            if (i == 5) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // пример цикла for для массивов
        int[] arr = {1, 3, 5, 7, 9};
        System.out.print("элементы массива: ");
        for (int elem : arr) {
            System.out.print(elem + " ");
        }
    }
}