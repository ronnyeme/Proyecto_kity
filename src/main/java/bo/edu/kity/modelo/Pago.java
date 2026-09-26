package bo.edu.kity.modelo;

import java.time.LocalDate;

public class Pago {

    // Atributos
    private int idPago;
    private int idPrestamo;
    private String numeroRecibo;
    private LocalDate fechaPago;
    private double montoPago;
    private double saldoRestante;
    private String tipoPago;
    private String observaciones;
    private LocalDate fechaRegistro;
    private double montoInteres;
private double montoCapital;
    // Constructor vacío
    public Pago() {
    }

    // Constructor completo
    public Pago(
            int idPago,
            int idPrestamo,
            String numeroRecibo,
            LocalDate fechaPago,
            double montoPago,
            double saldoRestante,
            String tipoPago,
            String observaciones,
            LocalDate fechaRegistro
    ) {

        this.idPago = idPago;
        this.idPrestamo = idPrestamo;
        this.numeroRecibo = numeroRecibo;
        this.fechaPago = fechaPago;
        this.montoPago = montoPago;
        this.saldoRestante = saldoRestante;
        this.tipoPago = tipoPago;
        this.observaciones = observaciones;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y setters

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public String getNumeroRecibo() {
        return numeroRecibo;
    }

    public void setNumeroRecibo(
            String numeroRecibo
    ) {
        this.numeroRecibo = numeroRecibo;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(
            LocalDate fechaPago
    ) {
        this.fechaPago = fechaPago;
    }

    public double getMontoPago() {
        return montoPago;
    }

    public void setMontoPago(
            double montoPago
    ) {
        this.montoPago = montoPago;
    }

    public double getSaldoRestante() {
        return saldoRestante;
    }

    public void setSaldoRestante(
            double saldoRestante
    ) {
        this.saldoRestante = saldoRestante;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(
            String tipoPago
    ) {
        this.tipoPago = tipoPago;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(
            String observaciones
    ) {
        this.observaciones = observaciones;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(
            LocalDate fechaRegistro
    ) {
        this.fechaRegistro = fechaRegistro;
    }

    // Métodos del modelo

    public void actualizarDatos(
            double montoPago,
            double saldoRestante,
            String tipoPago,
            String observaciones
    ) {

        this.montoPago = montoPago;
        this.saldoRestante = saldoRestante;
        this.tipoPago = tipoPago;
        this.observaciones = observaciones;
    }

    public boolean esPagoTotal() {

        return saldoRestante <= 0;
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

public double getMontoCapital() {
    return montoCapital;
}

public void setMontoCapital(
        double montoCapital
) {
    this.montoCapital =
            montoCapital;
}

    // Representación del objeto

    @Override
    public String toString() {

        return "Pago{"
                + "idPago=" + idPago
                + ", idPrestamo=" + idPrestamo
                + ", numeroRecibo='"
                + numeroRecibo + '\''
                + ", fechaPago="
                + fechaPago
                + ", montoPago="
                + montoPago
                + ", saldoRestante="
                + saldoRestante
                + ", tipoPago='"
                + tipoPago + '\''
                + ", observaciones='"
                + observaciones + '\''
                + ", fechaRegistro="
                + fechaRegistro
                + '}';
    }
}