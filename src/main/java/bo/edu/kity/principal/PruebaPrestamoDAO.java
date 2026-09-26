package bo.edu.kity.principal;

import java.time.LocalDate;
import java.util.List;

import bo.edu.kity.dao.PrestamoDAO;
import bo.edu.kity.modelo.Prestamo;

public class PruebaPrestamoDAO {

    public static void main(String[] args) {

      /*  // Crear el objeto Prestamo
        Prestamo prestamo = new Prestamo();

        // Relaciones
        prestamo.setIdCliente(1);
        prestamo.setIdUsuario(1);
        prestamo.setIdGarantia(1);

        // Datos del préstamo
        prestamo.setCodigoPrestamo(
                "PRE-001"
        );

        prestamo.setMontoPrestamo(
                2500.00
        );

        prestamo.setTasaInteres(
                10.00
        );

        prestamo.setPlazo(
                6
        );

        // Fechas
        prestamo.setFechaPrestamo(
                LocalDate.now()
        );

        prestamo.setFechaVencimiento(
                LocalDate.now().plusMonths(6)
        );

        // Saldo inicial
        prestamo.setSaldoPendiente(
                2500.00
        );

        // Datos adicionales
        prestamo.setObservaciones(
                "Préstamo registrado con "
                + "garantía de teléfono celular"
        );

        prestamo.setEstado(
                "ACTIVO"
        );

        prestamo.setFechaRegistro(
                LocalDate.now()
        );

        // Crear el DAO
        PrestamoDAO prestamoDAO =
                new PrestamoDAO();

        // Insertar el préstamo
        boolean resultado =
                prestamoDAO.insertar(
                        prestamo
                );

        // Mostrar resultado
        System.out.println();

        System.out.println(
                "--------------------------------"
        );

        System.out.println(
                "REGISTRO DE PRÉSTAMO"
        );

        System.out.println(
                "--------------------------------"
        );

        if (resultado) {

            System.out.println(
                    "Préstamo registrado "
                    + "correctamente."
            );

        } else {

            System.out.println(
                    "No se pudo registrar "
                    + "el préstamo."
            );
        }

        System.out.println(
                "--------------------------------"
        );
        */
       PrestamoDAO prestamoDAO =
        new PrestamoDAO();


       System.out.println();

System.out.println(
        "--------------------------------"
);

System.out.println(
        "BÚSQUEDA DE PRÉSTAMO"
);

System.out.println(
        "--------------------------------"
);

// Buscar el préstamo con ID 1
Prestamo prestamoEncontrado =
        prestamoDAO.buscarPorId(1);

if (prestamoEncontrado != null) {

    System.out.println(
            "Préstamo encontrado:"
    );

    System.out.println(
            "ID: "
            + prestamoEncontrado
                    .getIdPrestamo()
    );

    System.out.println(
            "ID del cliente: "
            + prestamoEncontrado
                    .getIdCliente()
    );

    System.out.println(
            "ID del usuario: "
            + prestamoEncontrado
                    .getIdUsuario()
    );

    System.out.println(
            "ID de la garantía: "
            + prestamoEncontrado
                    .getIdGarantia()
    );

    System.out.println(
            "Código: "
            + prestamoEncontrado
                    .getCodigoPrestamo()
    );

    System.out.println(
            "Monto del préstamo: Bs. "
            + prestamoEncontrado
                    .getMontoPrestamo()
    );

    System.out.println(
            "Tasa de interés: "
            + prestamoEncontrado
                    .getTasaInteres()
            + "%"
    );

    System.out.println(
            "Plazo: "
            + prestamoEncontrado
                    .getPlazo()
            + " meses"
    );

    System.out.println(
            "Fecha del préstamo: "
            + prestamoEncontrado
                    .getFechaPrestamo()
    );

    System.out.println(
            "Fecha de vencimiento: "
            + prestamoEncontrado
                    .getFechaVencimiento()
    );

    System.out.println(
            "Saldo pendiente: Bs. "
            + prestamoEncontrado
                    .getSaldoPendiente()
    );

    System.out.println(
            "Observaciones: "
            + prestamoEncontrado
                    .getObservaciones()
    );

    System.out.println(
            "Estado: "
            + prestamoEncontrado
                    .getEstado()
    );

    System.out.println(
            "Fecha de registro: "
            + prestamoEncontrado
                    .getFechaRegistro()
    );

} else {

    System.out.println(
            "No se encontró el préstamo "
            + "con el ID 1."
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
        "LISTA DE PRÉSTAMOS"
);

System.out.println(
        "--------------------------------"
);

// Obtener todos los préstamos
List<Prestamo> listaPrestamos =
        prestamoDAO.listar();

if (listaPrestamos.isEmpty()) {

    System.out.println(
            "No existen préstamos registrados."
    );

} else {

    for (Prestamo prestamoLista
            : listaPrestamos) {

        System.out.println(
                "ID: "
                + prestamoLista.getIdPrestamo()
        );

        System.out.println(
                "ID del cliente: "
                + prestamoLista.getIdCliente()
        );

        System.out.println(
                "ID del usuario: "
                + prestamoLista.getIdUsuario()
        );

        System.out.println(
                "ID de la garantía: "
                + prestamoLista.getIdGarantia()
        );

        System.out.println(
                "Código: "
                + prestamoLista.getCodigoPrestamo()
        );

        System.out.println(
                "Monto del préstamo: Bs. "
                + prestamoLista.getMontoPrestamo()
        );

        System.out.println(
                "Tasa de interés: "
                + prestamoLista.getTasaInteres()
                + "%"
        );

        System.out.println(
                "Plazo: "
                + prestamoLista.getPlazo()
                + " meses"
        );

        System.out.println(
                "Fecha del préstamo: "
                + prestamoLista.getFechaPrestamo()
        );

        System.out.println(
                "Fecha de vencimiento: "
                + prestamoLista.getFechaVencimiento()
        );

        System.out.println(
                "Saldo pendiente: Bs. "
                + prestamoLista.getSaldoPendiente()
        );

        System.out.println(
                "Observaciones: "
                + prestamoLista.getObservaciones()
        );

        System.out.println(
                "Estado: "
                + prestamoLista.getEstado()
        );

        System.out.println(
                "Fecha de registro: "
                + prestamoLista.getFechaRegistro()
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
        "ACTUALIZACIÓN DE PRÉSTAMO"
);

System.out.println(
        "--------------------------------"
);

// Buscar el préstamo con ID 1
Prestamo prestamoActualizar =
        prestamoDAO.buscarPorId(1);

if (prestamoActualizar != null) {

    // Modificar algunos datos
    prestamoActualizar.setMontoPrestamo(
            2800.00
    );

    prestamoActualizar.setTasaInteres(
            12.00
    );

    prestamoActualizar.setSaldoPendiente(
            2800.00
    );

    prestamoActualizar.setObservaciones(
            "Préstamo actualizado con "
            + "nuevas condiciones"
    );

    // Ejecutar la actualización
    boolean actualizado =
            prestamoDAO.actualizar(
                    prestamoActualizar
            );

    if (actualizado) {

        System.out.println(
                "Préstamo actualizado correctamente."
        );

    } else {

        System.out.println(
                "No se pudo actualizar el préstamo."
        );
    }

} else {

    System.out.println(
            "No se encontró el préstamo "
            + "con el ID 1."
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

// Volver a buscar el préstamo
Prestamo prestamoVerificado =
        prestamoDAO.buscarPorId(1);

if (prestamoVerificado != null) {

    System.out.println(
            "Préstamo encontrado:"
    );

    System.out.println(
            "ID: "
            + prestamoVerificado.getIdPrestamo()
    );

    System.out.println(
            "Código: "
            + prestamoVerificado.getCodigoPrestamo()
    );

    System.out.println(
            "Monto del préstamo: Bs. "
            + prestamoVerificado.getMontoPrestamo()
    );

    System.out.println(
            "Tasa de interés: "
            + prestamoVerificado.getTasaInteres()
            + "%"
    );

    System.out.println(
            "Saldo pendiente: Bs. "
            + prestamoVerificado.getSaldoPendiente()
    );

    System.out.println(
            "Observaciones: "
            + prestamoVerificado.getObservaciones()
    );

    System.out.println(
            "Estado: "
            + prestamoVerificado.getEstado()
    );

} else {

    System.out.println(
            "No se encontró el préstamo "
            + "con el ID 1."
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

// Crear un préstamo temporal
Prestamo prestamoTemporal =
        new Prestamo();

prestamoTemporal.setIdCliente(1);

prestamoTemporal.setIdUsuario(1);

prestamoTemporal.setIdGarantia(1);

prestamoTemporal.setCodigoPrestamo(
        "PRE-TEMP-001"
);

prestamoTemporal.setMontoPrestamo(
        1000.00
);

prestamoTemporal.setTasaInteres(
        5.00
);

prestamoTemporal.setPlazo(
        3
);

prestamoTemporal.setFechaPrestamo(
        LocalDate.now()
);

prestamoTemporal.setFechaVencimiento(
        LocalDate.now().plusMonths(3)
);

prestamoTemporal.setSaldoPendiente(
        1000.00
);

prestamoTemporal.setObservaciones(
        "Préstamo temporal para "
        + "probar la eliminación"
);

prestamoTemporal.setEstado(
        "ACTIVO"
);

prestamoTemporal.setFechaRegistro(
        LocalDate.now()
);

// Registrar el préstamo temporal
boolean insertado =
        prestamoDAO.insertar(
                prestamoTemporal
        );

if (insertado) {

    System.out.println(
            "Préstamo temporal registrado "
            + "correctamente."
    );

    // Buscar el préstamo temporal
    Prestamo prestamoTemporalEncontrado =
            null;

    for (Prestamo prestamoLista
            : prestamoDAO.listar()) {

        if (prestamoLista
                .getCodigoPrestamo()
                .equals("PRE-TEMP-001")) {

            prestamoTemporalEncontrado =
                    prestamoLista;

            break;
        }
    }

    if (prestamoTemporalEncontrado
            != null) {

        int idTemporal =
                prestamoTemporalEncontrado
                        .getIdPrestamo();

        System.out.println(
                "ID del préstamo temporal: "
                + idTemporal
        );

        // Eliminar el préstamo temporal
        boolean eliminado =
                prestamoDAO.eliminar(
                        idTemporal
                );

        if (eliminado) {

            System.out.println(
                    "Préstamo temporal eliminado "
                    + "correctamente."
            );

            // Verificar que ya no exista
            Prestamo verificacion =
                    prestamoDAO.buscarPorId(
                            idTemporal
                    );

            if (verificacion == null) {

                System.out.println(
                        "Verificación exitosa: "
                        + "el préstamo ya no existe."
                );

            } else {

                System.out.println(
                        "Advertencia: el préstamo "
                        + "todavía existe."
                );
            }

        } else {

            System.out.println(
                    "No se pudo eliminar el "
                    + "préstamo temporal."
            );
        }

    } else {

        System.out.println(
                "No se encontró el préstamo "
                + "temporal."
        );
    }

} else {

    System.out.println(
            "No se pudo registrar el "
            + "préstamo temporal."
    );
}

System.out.println(
        "--------------------------------"
);   
}

}