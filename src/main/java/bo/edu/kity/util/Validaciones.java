package bo.edu.kity.util;

import java.math.BigDecimal;

public final class Validaciones {

    private Validaciones() {}

    public static boolean esTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public static boolean esMontoPositivo(BigDecimal monto) {
        return monto != null && monto.compareTo(BigDecimal.ZERO) > 0;
    }

    public static boolean esMontoPositivo(double monto) {
        return !Double.isNaN(monto) && monto > 0;
    }

    public static boolean esCiValido(String ci) {
        return esTextoValido(ci) && ci.trim().matches("^[0-9]{5,10}(-[0-9A-Za-z]{1,3})?$");
    }

    public static boolean esTelefonoValido(String telefono) {
        return esTextoValido(telefono) && telefono.trim().matches("^[67][0-9]{7}$");
    }
}