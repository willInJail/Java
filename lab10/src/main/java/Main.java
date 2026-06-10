import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // практика 1: переприсваивание ссылок массивов
        int a1[] = {1, 2, 3, 4, 5};
        int a2[] = {6, 7, 8, 9, 10};
        a1 = a2; // Ссылка a1 теперь указывает на область памяти массива a2
        System.out.println("практика 1 (a1[0]): " + a1[0]); // Вывод: 6

        // практика 2: методы класса java.util.Arrays
        int[] arr = {5, 2, 8, 1, 9};

        // toString: получение строкового представления массива
        String str = Arrays.toString(arr);

        // sort: сортировка массива
        Arrays.sort(arr);

        // binarySearch: поиск индекса элемента (после сортировки)
        int index = Arrays.binarySearch(arr, 5);

        // equals: сравнение двух массивов по содержимому
        int[] arr2 = {1, 2, 5, 8, 9};
        boolean areEqual = Arrays.equals(arr, arr2);

        // compare: лексикографическое сравнение массивов
        int comparison = Arrays.compare(arr, arr2);

        System.out.println("практика 2:");
        System.out.println("toString: " + str);
        System.out.println("sort (индекс 5): " + index);
        System.out.println("equals: " + areEqual);
        System.out.println("compare: " + comparison);
    }
}