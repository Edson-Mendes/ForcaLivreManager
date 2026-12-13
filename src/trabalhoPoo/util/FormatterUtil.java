package trabalhoPoo.util;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

public abstract class FormatterUtil {

    public static final DateTimeFormatter horarioFormatter = DateTimeFormatter
        .ofPattern("dd/MM/yyyy E HH:mm", new Locale("pt", "BR"));

}
