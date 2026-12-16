// Utilidades.java
package bo.edu.kity.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public final class Utilidades {

    private static final DecimalFormat FORMATO_MONTO;

    static {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.US);
        FORMATO_MONTO = new DecimalFormat("#,##0.00", simbolos);
    }

    private Utilidades() {}

    public static String formatearMoneda(BigDecimal valor) {
        BigDecimal seguro = valor != null ? valor : BigDecimal.ZERO;
        return Constantes.MONEDA + " " + FORMATO_MONTO.format(seguro);
    }

    public static String formatearMoneda(double valor) {
        return Constantes.MONEDA + " " + FORMATO_MONTO.format(valor);
    }
}