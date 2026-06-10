import java.util.ArrayList;
import java.util.List;

// Базовый класс-обертка для демонстрации Практики #1
class Wrapper<T> {
    private T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

public class Main {

    // Метод для Практики #2: <? extends T> используется для безопасного чтения данных
    public static double sumOfList(List<? extends Number> list) {
        double sum = 0.0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    // Метод для Практики #2: <? super T> используется для безопасной записи данных
    public static void addNumbers(List<? super Integer> list) {
        for (int i = 1; i <= 3; i++) {
            list.add(i);
        }
    }

    public static void main(String[] args) {

        // === Практика #1 ===
        Wrapper<Integer> intWrapper = new Wrapper<>();
        intWrapper.setItem(42);

        // Проверка типа через instanceof с использованием wildcard <?>
        if (intWrapper instanceof Wrapper<?>) {
            System.out.println("Объект является экземпляром Wrapper");
        }


        // === Практика #2 ===
        // Демонстрация <? extends Number>: передаем список наследников (Double) для чтения
        List<Double> doubleList = List.of(1.5, 2.5, 3.5);
        System.out.println("Сумма элементов: " + sumOfList(doubleList));

        // Демонстрация <? super Integer>: передаем список предков (Number) для записи
        List<Number> numberList = new ArrayList<>();
        addNumbers(numberList);
        System.out.println("Список после добавления: " + numberList);
    }
}