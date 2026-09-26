package bo.edu.kity.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public class Auditoria {

    // Atributos
    private int idAuditoria;
    private int idUsuario;
    private String accion;
    private String descripcion;
    private LocalDate fecha;
    private LocalTime hora;

    // Constructor vacío
    public Auditoria() {
    }

    // Constructor completo
    public Auditoria(int idAuditoria, int idUsuario,
                     String accion, String descripcion,
                     LocalDate fecha, LocalTime hora) {

        this.idAuditoria = idAuditoria;
        this.idUsuario = idUsuario;
        this.accion = accion;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.hora = hora;
    }

    // Getters y setters

    public int getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(int idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    // Método del modelo
    public void registrarAccion(String accion, String descripcion) {
        this.accion = accion;
        this.descripcion = descripcion;
        this.fecha = LocalDate.now();
        this.hora = LocalTime.now();
    }

    // Representación del objeto
    @Override
    public String toString() {
        return "Auditoria{" +
                "idAuditoria=" + idAuditoria +
                ", idUsuario=" + idUsuario +
                ", accion='" + accion + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", fecha=" + fecha +
                ", hora=" + hora +
                '}';
    }
}