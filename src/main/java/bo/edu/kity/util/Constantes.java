package bo.edu.kity.util;

public final class Constantes {

    private Constantes() {}

    public static final String NOMBRE_EMPRESA = "PRÉSTAMOS Y CRÉDITOS KITY";
    public static final String MONEDA = "Bs.";
    public static final String FORMATO_FECHA = "dd/MM/yyyy";
    public static final String FORMATO_FECHA_SQL = "yyyy-MM-dd";

    // Estados de Préstamo
    public static final String ESTADO_ACTIVO = "ACTIVO";
    public static final String ESTADO_VENCIDO = "VENCIDO";
    public static final String ESTADO_PAGADO = "PAGADO";
    public static final String ESTADO_RENOVADO = "RENOVADO";
    public static final String ESTADO_ANULADO = "ANULADO";

    // Estados de Garantía
    public static final String GARANTIA_CUSTODIA = "EN_CUSTODIA";
    public static final String GARANTIA_DEVUELTA = "DEVUELTA";
    public static final String GARANTIA_REMATADA = "REMATADA";

    // Reglas base de negocio
    public static final double PORCENTAJE_MAXIMO_PRESTAMO = 0.80; // 80% del avalúo
    // Roles de Usuario
    public static final String ROL_ADMIN = "ADMIN";
    public static final String ROL_EMPLEADO = "EMPLEADO";
}
