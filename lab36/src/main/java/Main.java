class Ex1 extends Exception {}
class Ex2 extends Ex1 {}
class Ex3 extends Ex2 {}

public class Main {
    public static void main(String[] args) {
        // ситуация 1 обработка абсолютно идентичным образом через оператор |
        try {
            if (Math.random() > 0.5) {
                throw new ArithmeticException();
            } else {
                throw new IllegalArgumentException();
            }
        } catch (ArithmeticException | IllegalArgumentException e) {
            // оба исключения летят в один блок и обрабатываются одинаково
            System.out.println("поймали одно из похожих исключений " + e.getClass().getSimpleName());
        }

        // ситуация 2 обработка исключений из одной иерархии от младшего к старшему
        try {
            int choice = 2;
            if (choice == 3) throw new Ex3();
            if (choice == 2) throw new Ex2();
            throw new Ex1();
        } catch (Ex3 e) {
            System.out.println("поймали самый младший подкласс ex3");
        } catch (Ex2 e) {
            System.out.println("поймали средний подкласс ex2");
        } catch (Ex1 e) {
            System.out.println("поймали базовый класс ex1");
        }
    }
}