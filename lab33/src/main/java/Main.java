import java.util.Formatter;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        Formatter fmt = new Formatter();

        // практика 1 использование пяти обычных спецификаторов
        // %d - целое, %f - плавающая точка, %s - строка, %b - логическое, %% - знак процента
        fmt.format("целое %d, плавающее %f, строка %s, логика %b, знак %%", 10, 5.5, "java", true);
        System.out.println(fmt.toString());

        // практика 3 использование пяти спецификаторов времени и даты
        Formatter fmtTime = new Formatter();
        Calendar cal = Calendar.getInstance();

        // %tY - год, %tB - месяц, %tA - день недели, %tH - часы, %tM - минуты
        fmtTime.format("год %tY, месяц %tB, день %tA, час %tH, минуты %tM", cal, cal, cal, cal, cal);
        System.out.println(fmtTime.toString());

        // закрываем форматтеры
        fmt.close();
        fmtTime.close();
    }
}