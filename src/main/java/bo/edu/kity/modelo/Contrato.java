package bo.edu.kity.modelo;

import java.time.LocalDate;

public class Contrato {

    // Atributos
    private int idContrato;
    private int idPrestamo;
    private String numeroContrato;
    private LocalDate fechaEmision;
    private String lugarEmision;
    private double montoContrato;
    private String condiciones;
    private String observaciones;
    private String estado;
    private LocalDate fechaRegistro;

    // Constructor vacío
    public Contrato() {
    }

    // Constructor completo
    public Contrato(int idContrato, int idPrestamo,
                    String numeroContrato, LocalDate fechaEmision,
                    String lugarEmision, double montoContrato,
                    String condiciones, String observaciones,
                    String estado, LocalDate fechaRegistro) {

        this.idContrato = idContrato;
        this.idPrestamo = idPrestamo;
        this.numeroContrato = numeroContrato;
        this.fechaEmision = fechaEmision;
        this.lugarEmision = lugarEmision;
        this.montoContrato = montoContrato;
        this.condiciones = condiciones;
        this.observaciones = observaciones;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y setters

    public int getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(int idContrato) {
        this.idContrato = idContrato;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getLugarEmision() {
        return lugarEmision;
    }

    public void setLugarEmision(String lugarEmision) {
        this.lugarEmision = lugarEmision;
    }

    public double getMontoContrato() {
        return montoContrato;
    }

    public void setMontoContrato(double montoContrato) {
        this.montoContrato = montoContrato;
    }

    public String getCondiciones() {
        return condiciones;
    }

    public void setCondiciones(String condiciones) {
        this.condiciones = condiciones;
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

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    // Métodos del modelo

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public boolean estaActivo() {
        return "ACTIVO".equalsIgnoreCase(estado);
    }

    // Representación del objeto
    @Override
    public String toString() {
        return "Contrato{" +
                "idContrato=" + idContrato +
                ", idPrestamo=" + idPrestamo +
                ", numeroContrato='" + numeroContrato + '\'' +
                ", fechaEmision=" + fechaEmision +
                ", lugarEmision='" + lugarEmision + '\'' +
                ", montoContrato=" + montoContrato +
                ", condiciones='" + condiciones + '\'' +
                ", observaciones='" + observaciones + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}