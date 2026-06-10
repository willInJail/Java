public class Main {
    public static void main(String[] args) {
        // практика 2 использование try только с finally разрешено
        try {
            System.out.println("блок try работает");
        } finally {
            System.out.println("блок finally работает без catch");
        }

        /* практика 1 одиночный блок try недопустим
        try {
            System.out.println("ошибка одинокий try недопустим");
        }
        */

        /* практика 3 ошибка два блока finally подряд
        try {
            System.out.println("блок try");
        } finally {
            System.out.println("первый finally");
        } finally {
            System.out.println("ошибка два finally нельзя");
        }
        */
    }
}