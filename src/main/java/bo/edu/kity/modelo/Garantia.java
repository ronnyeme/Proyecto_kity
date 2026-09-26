package bo.edu.kity.modelo;

import java.time.LocalDate;

public class Garantia {

    // =====================================================
    // ATRIBUTOS
    // =====================================================

    private int idGarantia;

    private int idCliente;

    private String codigoGarantia;

    private String tipo;

    private String descripcion;

    private String marca;

    private String modelo;

    private String serie;

    private String color;

    private double valorEstimado;

    private String observaciones;

    private String estado;

    private LocalDate fechaRegistro;

    // =====================================================
    // CONSTRUCTOR VACÍO
    // =====================================================

    public Garantia() {
    }

    // =====================================================
    // CONSTRUCTOR COMPLETO
    // =====================================================

    public Garantia(
            int idGarantia,
            int idCliente,
            String codigoGarantia,
            String tipo,
            String descripcion,
            String marca,
            String modelo,
            String serie,
            String color,
            double valorEstimado,
            String observaciones,
            String estado,
            LocalDate fechaRegistro
    ) {

        this.idGarantia =
                idGarantia;

        this.idCliente =
                idCliente;

        this.codigoGarantia =
                codigoGarantia;

        this.tipo =
                tipo;

        this.descripcion =
                descripcion;

        this.marca =
                marca;

        this.modelo =
                modelo;

        this.serie =
                serie;

        this.color =
                color;

        this.valorEstimado =
                valorEstimado;

        this.observaciones =
                observaciones;

        this.estado =
                estado;

        this.fechaRegistro =
                fechaRegistro;
    }

    // =====================================================
    // GETTERS Y SETTERS
    // =====================================================

    public int getIdGarantia() {

        return idGarantia;
    }

    public void setIdGarantia(
            int idGarantia
    ) {

        this.idGarantia =
                idGarantia;
    }

    // =====================================================
    // CLIENTE / PROPIETARIO
    // =====================================================

    public int getIdCliente() {

        return idCliente;
    }

    public void setIdCliente(
            int idCliente
    ) {

        this.idCliente =
                idCliente;
    }

    // =====================================================
    // CÓDIGO
    // =====================================================

    public String getCodigoGarantia() {

        return codigoGarantia;
    }

    public void setCodigoGarantia(
            String codigoGarantia
    ) {

        this.codigoGarantia =
                codigoGarantia;
    }

    // =====================================================
    // TIPO
    // =====================================================

    public String getTipo() {

        return tipo;
    }

    public void setTipo(
            String tipo
    ) {

        this.tipo =
                tipo;
    }

    // =====================================================
    // DESCRIPCIÓN
    // =====================================================

    public String getDescripcion() {

        return descripcion;
    }

    public void setDescripcion(
            String descripcion
    ) {

        this.descripcion =
                descripcion;
    }

    // =====================================================
    // MARCA
    // =====================================================

    public String getMarca() {

        return marca;
    }

    public void setMarca(
            String marca
    ) {

        this.marca =
                marca;
    }

    // =====================================================
    // MODELO
    // =====================================================

    public String getModelo() {

        return modelo;
    }

    public void setModelo(
            String modelo
    ) {

        this.modelo =
                modelo;
    }

    // =====================================================
    // SERIE
    // =====================================================

    public String getSerie() {

        return serie;
    }

    public void setSerie(
            String serie
    ) {

        this.serie =
                serie;
    }

    // =====================================================
    // COLOR
    // =====================================================

    public String getColor() {

        return color;
    }

    public void setColor(
            String color
    ) {

        this.color =
                color;
    }

    // =====================================================
    // VALOR ESTIMADO
    // =====================================================

    public double getValorEstimado() {

        return valorEstimado;
    }

    public void setValorEstimado(
            double valorEstimado
    ) {

        this.valorEstimado =
                valorEstimado;
    }

    // =====================================================
    // OBSERVACIONES
    // =====================================================

    public String getObservaciones() {

        return observaciones;
    }

    public void setObservaciones(
            String observaciones
    ) {

        this.observaciones =
                observaciones;
    }

    // =====================================================
    // ESTADO
    // =====================================================

    public String getEstado() {

        return estado;
    }

    public void setEstado(
            String estado
    ) {

        this.estado =
                estado;
    }

    // =====================================================
    // FECHA DE REGISTRO
    // =====================================================

    public LocalDate getFechaRegistro() {

        return fechaRegistro;
    }

    public void setFechaRegistro(
            LocalDate fechaRegistro
    ) {

        this.fechaRegistro =
                fechaRegistro;
    }

    // =====================================================
    // MÉTODOS DEL MODELO
    // =====================================================

    public void actualizarEstado(
            String nuevoEstado
    ) {

        this.estado =
                nuevoEstado;
    }

    public double calcularValorPrestado() {

        return valorEstimado;
    }

    // =====================================================
    // REPRESENTACIÓN
    // =====================================================

    @Override
    public String toString() {

        return "Garantia{" +
                "idGarantia=" + idGarantia +
                ", idCliente=" + idCliente +
                ", codigoGarantia='" + codigoGarantia + '\'' +
                ", tipo='" + tipo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", serie='" + serie + '\'' +
                ", color='" + color + '\'' +
                ", valorEstimado=" + valorEstimado +
                ", observaciones='" + observaciones + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}