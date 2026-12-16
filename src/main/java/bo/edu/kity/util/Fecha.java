// Fecha.java
package bo.edu.kity.util;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public final class Fecha {

    private static final DateTimeFormatter FORMATO_UI = DateTimeFormatter.ofPattern(Constantes.FORMATO_FECHA);

    private Fecha() {}

    public static String formatear(LocalDate fecha) {
        return fecha != null ? fecha.format(FORMATO_UI) : "";
    }

    public static String formatear(Date fechaSql) {
        return fechaSql != null ? fechaSql.toLocalDate().format(FORMATO_UI) : "";
    }

    public static long diasEntre(LocalDate inicio, LocalDate fin) {
        if (inicio == null || fin == null) return 0;
        return ChronoUnit.DAYS.between(inicio, fin);
    }
}