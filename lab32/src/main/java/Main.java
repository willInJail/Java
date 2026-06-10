public class Main {
    public static void main(String[] args) {
        // практика 1 демонстрация десяти методов stringbuilder и stringbuffer
        StringBuilder sb = new StringBuilder("hello");

        System.out.println(sb.append(" java"));     // 1 добавляет текст в конец
        System.out.println(sb.insert(5, " world"));// 2 вставляет текст по индексу
        System.out.println(sb.delete(5, 11));       // 3 удаляет символы в диапазоне индексов
        System.out.println(sb.deleteCharAt(5));     // 4 удаляет один символ по индексу
        System.out.println(sb.replace(0, 5, "hi")); // 5 заменяет подстроку на новый текст
        System.out.println(sb.reverse());           // 6 разворачивает строку задом наперед
        sb.reverse(); // возвращаем обратно для следующих тестов
        System.out.println(sb.charAt(0));           // 7 возвращает символ по индексу
        System.out.println(sb.length());           // 8 возвращает текущую длину строки
        System.out.println(sb.substring(0, 2));     // 9 вырезает и возвращает подстроку

        sb.setLength(2);                            // 10 принудительно меняет длину обрезая лишнее
        System.out.println(sb);

        // практика 2 взаимное преобразование string stringbuilder и stringbuffer
        String str = "java";

        // из string в stringbuilder и stringbuffer через конструкторы
        StringBuilder fromStringSb = new StringBuilder(str);
        StringBuffer fromStringBuf = new StringBuffer(str);

        // из stringbuilder в stringbuffer и наоборот через конструктор и tostring
        StringBuffer sbToBuf = new StringBuffer(fromStringSb.toString());
        StringBuilder bufToSb = new StringBuilder(fromStringBuf.toString());

        // из stringbuilder и stringbuffer обратно в string через метод tostring
        String strFromSb = fromStringSb.toString();
        String strFromBuf = fromStringBuf.toString();
    }
}