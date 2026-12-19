package bo.edu.kity.modelo;

import bo.edu.kity.util.Constantes;
import java.time.LocalDate;

public class Usuario {

    private int idUsuario;
    private String usuario;
    private String contrasena;
    private String nombres;
    private String ci;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String telefono;
    private String correo;
    private String rol;
    private boolean estado;
    private LocalDate fechaRegistro;

    public Usuario() {
        this.rol = Constantes.ROL_EMPLEADO;
    }

    // Constructor original (mantiene compatibilidad con código existente)
    public Usuario(
            int idUsuario,
            String usuario,
            String contrasena,
            String nombres,
            String ci,
            String apellidoPaterno,
            String apellidoMaterno,
            String telefono,
            String correo,
            boolean estado,
            LocalDate fechaRegistro
    ) {
        this(idUsuario, usuario, contrasena, nombres, ci,
                apellidoPaterno, apellidoMaterno, telefono, correo,
                Constantes.ROL_EMPLEADO, estado, fechaRegistro);
    }

    // Constructor completo con rol
    public Usuario(
            int idUsuario,
            String usuario,
            String contrasena,
            String nombres,
            String ci,
            String apellidoPaterno,
            String apellidoMaterno,
            String telefono,
            String correo,
            String rol,
            boolean estado,
            LocalDate fechaRegistro
    ) {
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.nombres = nombres;
        this.ci = ci;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.telefono = telefono;
        this.correo = correo;
        this.rol = (rol != null && !rol.isBlank()) ? rol.trim().toUpperCase() : Constantes.ROL_EMPLEADO;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = (rol != null && !rol.isBlank()) ? rol.trim().toUpperCase() : Constantes.ROL_EMPLEADO;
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

    public boolean esAdmin() {
        return Constantes.ROL_ADMIN.equalsIgnoreCase(this.rol);
    }

    public boolean autenticar() {
        return estado;
    }

    public void cambiarContrasena(String nuevaContrasena) {
        this.contrasena = nuevaContrasena;
    }

    public String obtenerNombreCompleto() {
        String nombreCompleto = nombres + " " + apellidoPaterno;
        if (apellidoMaterno != null && !apellidoMaterno.isBlank()) {
            nombreCompleto += " " + apellidoMaterno;
        }
        return nombreCompleto;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", usuario='" + usuario + '\'' +
                ", nombres='" + nombres + '\'' +
                ", ci='" + ci + '\'' +
                ", apellidoPaterno='" + apellidoPaterno + '\'' +
                ", apellidoMaterno='" + apellidoMaterno + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                ", rol='" + rol + '\'' +
                ", estado=" + estado +
                ", fechaRegistro=" + fechaRegistro +
                '}';
    }
}