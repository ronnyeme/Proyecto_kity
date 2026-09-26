package bo.edu.kity.modelo;

import java.time.LocalDate;

public class Cliente {

    // Atributos
    private int idCliente;
    private String ci;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String telefono;
    private String direccion;
    private String correo;
    private boolean estado;
    private LocalDate fechaRegistro;

    // Constructor vacío
    public Cliente() {
    }

    // Constructor completo
    public Cliente(int idCliente, String ci, String nombres,
                   String apellidoPaterno, String apellidoMaterno,
                   String telefono, String direccion, String correo,
                   boolean estado, LocalDate fechaRegistro) {

        this.idCliente = idCliente;
        this.ci = ci;
        this.nombres = nombres;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.telefono = telefono;
        this.direccion = direccion;
        this.correo = correo;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y setters
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    // Métodos del modelo
    public void actualizarDatos(String telefono, String direccion, String correo) {
        this.telefono = telefono;
        this.direccion = direccion;
        this.correo = correo;
    }

    public String obtenerNombreCompleto() {
        String nombreCompleto = nombres + " " + apellidoPaterno;

        if (apellidoMaterno != null && !apellidoMaterno.isBlank()) {
            nombreCompleto += " " + apellidoMaterno;
        }

        return nombreCompleto;
    }

    // Representación del objeto
    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + idCliente +
                ", ci='" + ci + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidoPaterno='" + apellidoPaterno + '\'' +
                ", apellidoMaterno='" + apellidoMaterno + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                ", correo='" + correo + '\'' +
                ", estado=" + estado +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}