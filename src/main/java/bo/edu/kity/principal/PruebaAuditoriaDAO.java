package bo.edu.kity.principal;

import java.util.List;

import bo.edu.kity.dao.AuditoriaDAO;
import bo.edu.kity.modelo.Auditoria;
public class PruebaAuditoriaDAO {

    public static void main(String[] args) {

        /*
        // Crear el objeto Auditoria
        Auditoria auditoria =
                new Auditoria();

        auditoria.setIdUsuario(1);

        auditoria.setAccion(
                "REGISTRO DE AUDITORÍA"
        );

        auditoria.setDescripcion(
                "Se registró la primera "
                + "auditoría del sistema Kity."
        );

        auditoria.setFecha(
                LocalDate.now()
        );

        auditoria.setHora(
                LocalTime.now()
        );

        // Registrar la auditoría
        boolean resultado =
                auditoriaDAO.insertar(
                        auditoria
                );

        System.out.println();

        System.out.println(
                "--------------------------------"
        );

        System.out.println(
                "REGISTRO DE AUDITORÍA"
        );

        System.out.println(
                "--------------------------------"
        );

        if (resultado) {

            System.out.println(
                    "Auditoría registrada "
                    + "correctamente."
            );

        } else {

            System.out.println(
                    "No se pudo registrar "
                    + "la auditoría."
            );
        }

        System.out.println(
                "--------------------------------"
        );
        */

        // Crear el DAO
        AuditoriaDAO auditoriaDAO =
                new AuditoriaDAO();

        System.out.println();

        System.out.println(
                "--------------------------------"
        );

        System.out.println(
                "BÚSQUEDA DE AUDITORÍA"
        );

        System.out.println(
                "--------------------------------"
        );

        // Buscar la auditoría con ID 1
        Auditoria auditoriaEncontrada =
                auditoriaDAO.buscarPorId(1);

        if (auditoriaEncontrada != null) {

            System.out.println(
                    "Auditoría encontrada:"
            );

            System.out.println(
                    "ID: "
                    + auditoriaEncontrada
                            .getIdAuditoria()
            );

            System.out.println(
                    "ID del usuario: "
                    + auditoriaEncontrada
                            .getIdUsuario()
            );

            System.out.println(
                    "Acción: "
                    + auditoriaEncontrada
                            .getAccion()
            );

            System.out.println(
                    "Descripción: "
                    + auditoriaEncontrada
                            .getDescripcion()
            );

            System.out.println(
                    "Fecha: "
                    + auditoriaEncontrada
                            .getFecha()
            );

            System.out.println(
                    "Hora: "
                    + auditoriaEncontrada
                            .getHora()
            );

        } else {

            System.out.println(
                    "No se encontró la "
                    + "auditoría con el ID 1."
            );
        }

        System.out.println(
                "--------------------------------"
        );
        System.out.println();

System.out.println(
        "--------------------------------"
);

System.out.println(
        "LISTA DE AUDITORÍAS"
);

System.out.println(
        "--------------------------------"
);

// Obtener todas las auditorías
List<Auditoria> listaAuditorias =
        auditoriaDAO.listar();

if (listaAuditorias.isEmpty()) {

    System.out.println(
            "No existen auditorías registradas."
    );

} else {

    for (Auditoria auditoriaLista
            : listaAuditorias) {

        System.out.println(
                "ID: "
                + auditoriaLista
                        .getIdAuditoria()
        );

        System.out.println(
                "ID del usuario: "
                + auditoriaLista
                        .getIdUsuario()
        );

        System.out.println(
                "Acción: "
                + auditoriaLista
                        .getAccion()
        );

        System.out.println(
                "Descripción: "
                + auditoriaLista
                        .getDescripcion()
        );

        System.out.println(
                "Fecha: "
                + auditoriaLista
                        .getFecha()
        );

        System.out.println(
                "Hora: "
                + auditoriaLista
                        .getHora()
        );

        System.out.println(
                "--------------------------------"
        );
    }
}
System.out.println();

System.out.println(
        "--------------------------------"
);

System.out.println(
        "ACTUALIZACIÓN DE AUDITORÍA"
);

System.out.println(
        "--------------------------------"
);

// Buscar la auditoría con ID 1
Auditoria auditoriaActualizar =
        auditoriaDAO.buscarPorId(1);

if (auditoriaActualizar != null) {

    // Modificar los datos
    auditoriaActualizar.setAccion(
            "ACTUALIZACIÓN DE AUDITORÍA"
    );

    auditoriaActualizar.setDescripcion(
            "Se actualizaron los datos "
            + "de la auditoría del sistema Kity."
    );

    // Ejecutar la actualización
    boolean actualizado =
            auditoriaDAO.actualizar(
                    auditoriaActualizar
            );

    if (actualizado) {

        System.out.println(
                "Auditoría actualizada "
                + "correctamente."
        );

    } else {

        System.out.println(
                "No se pudo actualizar "
                + "la auditoría."
        );
    }

} else {

    System.out.println(
            "No se encontró la "
            + "auditoría con el ID 1."
    );
}

System.out.println(
        "--------------------------------"
);
System.out.println();

System.out.println(
        "--------------------------------"
);

System.out.println(
        "VERIFICACIÓN DE ACTUALIZACIÓN"
);

System.out.println(
        "--------------------------------"
);

// Buscar nuevamente la auditoría
Auditoria auditoriaVerificada =
        auditoriaDAO.buscarPorId(1);

if (auditoriaVerificada != null) {

    System.out.println(
            "Auditoría encontrada:"
    );

    System.out.println(
            "ID: "
            + auditoriaVerificada
                    .getIdAuditoria()
    );

    System.out.println(
            "ID del usuario: "
            + auditoriaVerificada
                    .getIdUsuario()
    );

    System.out.println(
            "Acción: "
            + auditoriaVerificada
                    .getAccion()
    );

    System.out.println(
            "Descripción: "
            + auditoriaVerificada
                    .getDescripcion()
    );

    System.out.println(
            "Fecha: "
            + auditoriaVerificada
                    .getFecha()
    );

    System.out.println(
            "Hora: "
            + auditoriaVerificada
                    .getHora()
    );

} else {

    System.out.println(
            "No se encontró la auditoría "
            + "después de actualizarla."
    );
}

System.out.println(
        "--------------------------------"
);

System.out.println();

System.out.println(
        "--------------------------------"
);

System.out.println(
        "PRUEBA DE ELIMINACIÓN"
);

System.out.println(
        "--------------------------------"
);

// Crear una auditoría temporal
Auditoria auditoriaTemporal =
        new Auditoria();

auditoriaTemporal.setIdUsuario(1);

auditoriaTemporal.setAccion(
        "AUDITORÍA TEMPORAL"
);

auditoriaTemporal.setDescripcion(
        "Registro temporal para "
        + "probar la eliminación."
);

auditoriaTemporal.setFecha(
        java.time.LocalDate.now()
);

auditoriaTemporal.setHora(
        java.time.LocalTime.now()
);

// Registrar la auditoría temporal
boolean insertado =
        auditoriaDAO.insertar(
                auditoriaTemporal
        );

if (insertado) {

    System.out.println(
            "Auditoría temporal registrada correctamente."
    );

    Auditoria auditoriaTemporalEncontrada =
            null;

    for (Auditoria auditoriaLista
            : auditoriaDAO.listar()) {

        if (auditoriaLista.getAccion().equals(
                "AUDITORÍA TEMPORAL")) {

            auditoriaTemporalEncontrada =
                    auditoriaLista;

            break;
        }
    }

    if (auditoriaTemporalEncontrada != null) {

        int idTemporal =
                auditoriaTemporalEncontrada
                        .getIdAuditoria();

        System.out.println(
                "ID de la auditoría temporal: "
                + idTemporal
        );

        boolean eliminado =
                auditoriaDAO.eliminar(
                        idTemporal
                );

        if (eliminado) {

            System.out.println(
                    "Auditoría temporal eliminada correctamente."
            );

            Auditoria verificacion =
                    auditoriaDAO.buscarPorId(
                            idTemporal
                    );

            if (verificacion == null) {

                System.out.println(
                        "Verificación exitosa: la auditoría ya no existe."
                );

            } else {

                System.out.println(
                        "Advertencia: la auditoría todavía existe."
                );
            }

        } else {

            System.out.println(
                    "No se pudo eliminar la auditoría temporal."
            );
        }

    } else {

        System.out.println(
                "No se encontró la auditoría temporal."
        );
    }

} else {

    System.out.println(
            "No se pudo registrar la auditoría temporal."
    );
}

System.out.println(
        "--------------------------------"
);
    }
}