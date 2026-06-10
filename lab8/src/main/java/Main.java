public class Main {
    public static void main(String[] args) {
        // практика 1: типы переменных в switch
        // допустимые типы: byte, short, int, char, string, enum
        int intVal = 1;
        String strVal = "hello";
        char charVal = 'A';

        switch (intVal) {
            case 1: break;
        }

        switch (strVal) {
            case "hello": break;
        }

        switch (charVal) {
            case 'A': break;
        }

        // практика 2: отсутствие break (fall-through)
        int i = 0;
        int value = 2;

        switch (value) {
            case 1:
                i = 1;
                break;
            case 2:
                i = 2; // при попадании сюда выполнение пойдет дальше без проверки case 3
            case 3:
                i = 3; // переменная i станет равной 3, так как break отсутствует
                break;
        }
        System.out.println("результат i: " + i);
    }
}