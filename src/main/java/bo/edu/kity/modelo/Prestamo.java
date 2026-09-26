package bo.edu.kity.modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Prestamo {

    // Atributos
    private int idPrestamo;

    private int idCliente;
    private int idUsuario;
    private int idGarantia;

    private String codigoPrestamo;

    private double montoPrestamo;
    private double tasaInteres;

    private int plazo;

    private LocalDate fechaPrestamo;
    private LocalDate fechaVencimiento;

    private double saldoPendiente;
    private double interesPendiente;

    private String observaciones;
    private String estado;

    // Nuevos campos para anulación
    private String motivoAnulacion;
    private LocalDateTime fechaAnulacion;
    private Integer idUsuarioAnulacion;

    private LocalDate fechaRegistro;

    // Constructor vacío
    public Prestamo() {
    }

    // Constructor completo actual
    public Prestamo(
            int idPrestamo,
            int idCliente,
            int idUsuario,
            int idGarantia,
            String codigoPrestamo,
            double montoPrestamo,
            double tasaInteres,
            int plazo,
            LocalDate fechaPrestamo,
            LocalDate fechaVencimiento,
            double saldoPendiente,
            String observaciones,
            String estado,
            LocalDate fechaRegistro
    ) {

        this.idPrestamo = idPrestamo;

        this.idCliente = idCliente;
        this.idUsuario = idUsuario;
        this.idGarantia = idGarantia;

        this.codigoPrestamo = codigoPrestamo;

        this.montoPrestamo = montoPrestamo;
        this.tasaInteres = tasaInteres;

        this.plazo = plazo;

        this.fechaPrestamo = fechaPrestamo;
        this.fechaVencimiento = fechaVencimiento;

        this.saldoPendiente = saldoPendiente;

        this.observaciones = observaciones;
        this.estado = estado;

        this.fechaRegistro = fechaRegistro;
    }

    // Getters y setters

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdGarantia() {
        return idGarantia;
    }

    public void setIdGarantia(int idGarantia) {
        this.idGarantia = idGarantia;
    }

    public String getCodigoPrestamo() {
        return codigoPrestamo;
    }

    public void setCodigoPrestamo(String codigoPrestamo) {
        this.codigoPrestamo = codigoPrestamo;
    }

    public double getMontoPrestamo() {
        return montoPrestamo;
    }

    public void setMontoPrestamo(double montoPrestamo) {
        this.montoPrestamo = montoPrestamo;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(double tasaInteres) {
        this.tasaInteres = tasaInteres;
    }

    public int getPlazo() {
        return plazo;
    }

    public void setPlazo(int plazo) {
        this.plazo = plazo;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public double getSaldoPendiente() {
        return saldoPendiente;
    }

    public void setSaldoPendiente(double saldoPendiente) {
        this.saldoPendiente = saldoPendiente;
    }

    public double getInteresPendiente() {
        return interesPendiente;
    }

    public void setInteresPendiente(double interesPendiente) {
        this.interesPendiente = interesPendiente;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Nuevos getters y setters de anulación

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public LocalDateTime getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(LocalDateTime fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public Integer getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(Integer idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    // Métodos del modelo

    public void actualizarSaldo(double nuevoSaldo) {
        this.saldoPendiente = nuevoSaldo;
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public double calcularMontoInteres() {
        return montoPrestamo * tasaInteres / 100;
    }

    // Representación del objeto

    @Override
    public String toString() {

        return "Prestamo{"
                + "idPrestamo=" + idPrestamo
                + ", idCliente=" + idCliente
                + ", idUsuario=" + idUsuario
                + ", idGarantia=" + idGarantia
                + ", codigoPrestamo='" + codigoPrestamo + '\''
                + ", montoPrestamo=" + montoPrestamo
                + ", tasaInteres=" + tasaInteres
                + ", plazo=" + plazo
                + ", fechaPrestamo=" + fechaPrestamo
                + ", fechaVencimiento=" + fechaVencimiento
                + ", saldoPendiente=" + saldoPendiente
                + ", interesPendiente=" + interesPendiente
                + ", observaciones='" + observaciones + '\''
                + ", estado='" + estado + '\''
                + ", motivoAnulacion='" + motivoAnulacion + '\''
                + ", fechaAnulacion=" + fechaAnulacion
                + ", idUsuarioAnulacion=" + idUsuarioAnulacion
                + ", fechaRegistro=" + fechaRegistro
                + '}';
    }
}