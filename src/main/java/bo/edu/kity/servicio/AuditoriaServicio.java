package bo.edu.kity.servicio;

import java.time.LocalDate;
import java.time.LocalTime;

import bo.edu.kity.dao.AuditoriaDAO;
import bo.edu.kity.modelo.Auditoria;

public class AuditoriaServicio {

    private final AuditoriaDAO auditoriaDAO;

    public AuditoriaServicio() {

        auditoriaDAO =
                new AuditoriaDAO();
    }

    public boolean registrar(
            int idUsuario,
            String accion,
            String descripcion
    ) {

        if (idUsuario <= 0) {
            return false;
        }

        if (accion == null
                || accion.isBlank()) {

            return false;
        }

        if (descripcion == null
                || descripcion.isBlank()) {

            return false;
        }

        Auditoria auditoria =
                new Auditoria();

        auditoria.setIdUsuario(
                idUsuario
        );

        auditoria.setAccion(
                accion.trim()
        );

        auditoria.setDescripcion(
                descripcion.trim()
        );

        auditoria.setFecha(
                LocalDate.now()
        );

        auditoria.setHora(
                LocalTime.now()
                        .withNano(0)
        );

        return auditoriaDAO.insertar(
                auditoria
        );
    }
}