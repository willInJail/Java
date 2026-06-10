import java.util.StringJoiner;

public class Main {
    public static void main(String[] args) {
        // практика 1 демонстрация десяти методов класса string
        String s = " hello java ";

        System.out.println(s.length());       // 1 возвращает длину строки
        System.out.println(s.trim());         // 2 удаляет пробелы по краям
        System.out.println(s.toUpperCase());  // 3 переводит в верхний регистр
        System.out.println(s.contains("java"));// 4 проверяет содержит ли подстроку
        System.out.println(s.replace("a", "o"));// 5 заменяет символы
        System.out.println(s.substring(7, 11));// 6 вырезает подстроку по индексам
        System.out.println(s.charAt(1));      // 7 возвращает символ по индексу
        System.out.println(s.isEmpty());      // 8 проверяет пустая ли строка
        System.out.println(s.startsWith(" ")); // 9 проверяет начинается ли с префикса
        System.out.println(s.endsWith(" "));   // 10 проверяет заканчивается ли на суффикс

        // практика 2 использование класса stringjoiner
        // создает строку объединяя элементы через запятую с префиксом и суффиксом
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        sj.add("один");
        sj.add("два");
        sj.add("три");
        System.out.println(sj.toString());

        // практика 3 текстовые блоки из трех двойных кавычек
        String textBlock = """
                строка 1
                строка 2
                строка 3
                """;
        System.out.print(textBlock);
    }
}