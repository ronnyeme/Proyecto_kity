package bo.edu.kity.modelo;

import java.time.LocalDate;

public class Renovacion {

    private int idRenovacion;
    private int idPrestamo;
    private int idUsuario;

    private String codigoRenovacion;
    private int numeroRenovacion;

    private LocalDate fechaRenovacion;

    private double capitalBase;
    private double tasaInteres;
    private double montoInteres;

    private int mesesRenovados;

    private LocalDate fechaVencimientoAnterior;
    private LocalDate nuevaFechaVencimiento;

    private String observaciones;

    private LocalDate fechaRegistro;

    public Renovacion() {
    }

    public Renovacion(
            int idRenovacion,
            int idPrestamo,
            int idUsuario,
            String codigoRenovacion,
            int numeroRenovacion,
            LocalDate fechaRenovacion,
            double capitalBase,
            double tasaInteres,
            double montoInteres,
            int mesesRenovados,
            LocalDate fechaVencimientoAnterior,
            LocalDate nuevaFechaVencimiento,
            String observaciones,
            LocalDate fechaRegistro
    ) {

        this.idRenovacion = idRenovacion;
        this.idPrestamo = idPrestamo;
        this.idUsuario = idUsuario;
        this.codigoRenovacion = codigoRenovacion;
        this.numeroRenovacion = numeroRenovacion;
        this.fechaRenovacion = fechaRenovacion;
        this.capitalBase = capitalBase;
        this.tasaInteres = tasaInteres;
        this.montoInteres = montoInteres;
        this.mesesRenovados = mesesRenovados;
        this.fechaVencimientoAnterior =
                fechaVencimientoAnterior;

        this.nuevaFechaVencimiento =
                nuevaFechaVencimiento;

        this.observaciones = observaciones;
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdRenovacion() {
        return idRenovacion;
    }

    public void setIdRenovacion(
            int idRenovacion
    ) {
        this.idRenovacion = idRenovacion;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(
            int idPrestamo
    ) {
        this.idPrestamo = idPrestamo;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(
            int idUsuario
    ) {
        this.idUsuario = idUsuario;
    }

    public String getCodigoRenovacion() {
        return codigoRenovacion;
    }

    public void setCodigoRenovacion(
            String codigoRenovacion
    ) {
        this.codigoRenovacion =
                codigoRenovacion;
    }

    public int getNumeroRenovacion() {
        return numeroRenovacion;
    }

    public void setNumeroRenovacion(
            int numeroRenovacion
    ) {
        this.numeroRenovacion =
                numeroRenovacion;
    }

    public LocalDate getFechaRenovacion() {
        return fechaRenovacion;
    }

    public void setFechaRenovacion(
            LocalDate fechaRenovacion
    ) {
        this.fechaRenovacion =
                fechaRenovacion;
    }

    public double getCapitalBase() {
        return capitalBase;
    }

    public void setCapitalBase(
            double capitalBase
    ) {
        this.capitalBase = capitalBase;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(
            double tasaInteres
    ) {
        this.tasaInteres = tasaInteres;
    }

    public double getMontoInteres() {
        return montoInteres;
    }

    public void setMontoInteres(
            double montoInteres
    ) {
        this.montoInteres =
                montoInteres;
    }

    public int getMesesRenovados() {
        return mesesRenovados;
    }

    public void setMesesRenovados(
            int mesesRenovados
    ) {
        this.mesesRenovados =
                mesesRenovados;
    }

    public LocalDate getFechaVencimientoAnterior() {
        return fechaVencimientoAnterior;
    }

    public void setFechaVencimientoAnterior(
            LocalDate fechaVencimientoAnterior
    ) {
        this.fechaVencimientoAnterior =
                fechaVencimientoAnterior;
    }

    public LocalDate getNuevaFechaVencimiento() {
        return nuevaFechaVencimiento;
    }

    public void setNuevaFechaVencimiento(
            LocalDate nuevaFechaVencimiento
    ) {
        this.nuevaFechaVencimiento =
                nuevaFechaVencimiento;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(
            String observaciones
    ) {
        this.observaciones =
                observaciones;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(
            LocalDate fechaRegistro
    ) {
        this.fechaRegistro =
                fechaRegistro;
    }

    // Cálculo automático del interés
    public double calcularMontoInteres() {

        return capitalBase
                * tasaInteres
                / 100.0;
    }

    // Calcular automáticamente la nueva fecha
    public LocalDate calcularNuevaFechaVencimiento() {

        if (fechaVencimientoAnterior == null) {
            return null;
        }

        return fechaVencimientoAnterior
                .plusMonths(
                        mesesRenovados
                );
    }

    @Override
    public String toString() {

        return "Renovacion{"
                + "idRenovacion="
                + idRenovacion
                + ", idPrestamo="
                + idPrestamo
                + ", idUsuario="
                + idUsuario
                + ", codigoRenovacion='"
                + codigoRenovacion + '\''
                + ", numeroRenovacion="
                + numeroRenovacion
                + ", fechaRenovacion="
                + fechaRenovacion
                + ", capitalBase="
                + capitalBase
                + ", tasaInteres="
                + tasaInteres
                + ", montoInteres="
                + montoInteres
                + ", mesesRenovados="
                + mesesRenovados
                + ", fechaVencimientoAnterior="
                + fechaVencimientoAnterior
                + ", nuevaFechaVencimiento="
                + nuevaFechaVencimiento
                + ", observaciones='"
                + observaciones + '\''
                + ", fechaRegistro="
                + fechaRegistro
                + '}';
    }
}