package bo.edu.kity.principal;


import java.time.LocalDate;
import java.util.List;

import bo.edu.kity.dao.PagoDAO;
import bo.edu.kity.modelo.Pago;
public class PruebaPagoDAO {

    public static void main(String[] args) {

       /* // Crear el objeto Pago
        Pago pago = new Pago();

        pago.setIdPrestamo(1);

        pago.setNumeroRecibo(
                "REC-001"
        );

        pago.setFechaPago(
                LocalDate.now()
        );

        pago.setMontoPago(
                500.00
        );

        pago.setSaldoRestante(
                2300.00
        );

        pago.setTipoPago(
                "PAGO PARCIAL"
        );

        pago.setObservaciones(
                "Primer pago realizado "
                + "por el cliente"
        );

        pago.setFechaRegistro(
                LocalDate.now()
        );

        // Crear el DAO
       */ PagoDAO pagoDAO =
                new PagoDAO();
/*
        // Insertar el pago
        boolean resultado =
                pagoDAO.insertar(pago);

        System.out.println();

        System.out.println(
                "--------------------------------"
        );

        System.out.println(
                "REGISTRO DE PAGO"
        );

        System.out.println(
                "--------------------------------"
        );

        if (resultado) {

            System.out.println(
                    "Pago registrado correctamente."
            );

        } else {

            System.out.println(
                    "No se pudo registrar el pago."
            );
        }

        System.out.println(
                "--------------------------------"
        );*/
        System.out.println();

System.out.println(
        "--------------------------------"
);

System.out.println(
        "BÚSQUEDA DE PAGO"
);

System.out.println(
        "--------------------------------"
);

// Buscar el pago con ID 1
Pago pagoEncontrado =
        pagoDAO.buscarPorId(1);

if (pagoEncontrado != null) {

    System.out.println(
            "Pago encontrado:"
    );

    System.out.println(
            "ID: "
            + pagoEncontrado.getIdPago()
    );

    System.out.println(
            "ID del préstamo: "
            + pagoEncontrado.getIdPrestamo()
    );

    System.out.println(
            "Número de recibo: "
            + pagoEncontrado.getNumeroRecibo()
    );

    System.out.println(
            "Fecha del pago: "
            + pagoEncontrado.getFechaPago()
    );

    System.out.println(
            "Monto pagado: Bs. "
            + pagoEncontrado.getMontoPago()
    );

    System.out.println(
            "Saldo restante: Bs. "
            + pagoEncontrado.getSaldoRestante()
    );

    System.out.println(
            "Tipo de pago: "
            + pagoEncontrado.getTipoPago()
    );

    System.out.println(
            "Observaciones: "
            + pagoEncontrado.getObservaciones()
    );

    System.out.println(
            "Fecha de registro: "
            + pagoEncontrado.getFechaRegistro()
    );

} else {

    System.out.println(
            "No se encontró ningún pago "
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
        "LISTA DE PAGOS"
);

System.out.println(
        "--------------------------------"
);

// Obtener la lista de pagos
List<Pago> listaPagos =
        pagoDAO.listar();

if (listaPagos.isEmpty()) {

    System.out.println(
            "No existen pagos registrados."
    );

} else {

    for (Pago pagoLista : listaPagos) {

        System.out.println(
                "ID: "
                + pagoLista.getIdPago()
        );

        System.out.println(
                "ID del préstamo: "
                + pagoLista.getIdPrestamo()
        );

        System.out.println(
                "Número de recibo: "
                + pagoLista.getNumeroRecibo()
        );

        System.out.println(
                "Fecha del pago: "
                + pagoLista.getFechaPago()
        );

        System.out.println(
                "Monto pagado: Bs. "
                + pagoLista.getMontoPago()
        );

        System.out.println(
                "Saldo restante: Bs. "
                + pagoLista.getSaldoRestante()
        );

        System.out.println(
                "Tipo de pago: "
                + pagoLista.getTipoPago()
        );

        System.out.println(
                "Observaciones: "
                + pagoLista.getObservaciones()
        );

        System.out.println(
                "Fecha de registro: "
                + pagoLista.getFechaRegistro()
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
        "ACTUALIZACIÓN DE PAGO"
);

System.out.println(
        "--------------------------------"
);

// Buscar el pago con ID 1
Pago pagoActualizar =
        pagoDAO.buscarPorId(1);

if (pagoActualizar != null) {

    // Modificar algunos datos
    pagoActualizar.setMontoPago(
            700.00
    );

    pagoActualizar.setSaldoRestante(
            2100.00
    );

    pagoActualizar.setTipoPago(
            "PAGO PARCIAL"
    );

    pagoActualizar.setObservaciones(
            "Pago actualizado por el cliente"
    );

    // Ejecutar la actualización
    boolean actualizado =
            pagoDAO.actualizar(
                    pagoActualizar
            );

    if (actualizado) {

        System.out.println(
                "Pago actualizado correctamente."
        );

    } else {

        System.out.println(
                "No se pudo actualizar el pago."
        );
    }

} else {

    System.out.println(
            "No se encontró el pago "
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

// Volver a buscar el pago con ID 1
Pago pagoVerificado =
        pagoDAO.buscarPorId(1);

if (pagoVerificado != null) {

    System.out.println(
            "Pago encontrado:"
    );

    System.out.println(
            "ID: "
            + pagoVerificado.getIdPago()
    );

    System.out.println(
            "Número de recibo: "
            + pagoVerificado.getNumeroRecibo()
    );

    System.out.println(
            "Monto pagado: Bs. "
            + pagoVerificado.getMontoPago()
    );

    System.out.println(
            "Saldo restante: Bs. "
            + pagoVerificado.getSaldoRestante()
    );

    System.out.println(
            "Tipo de pago: "
            + pagoVerificado.getTipoPago()
    );

    System.out.println(
            "Observaciones: "
            + pagoVerificado.getObservaciones()
    );

} else {

    System.out.println(
            "No se encontró el pago "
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

// Crear un pago temporal
Pago pagoTemporal = new Pago();

pagoTemporal.setIdPrestamo(1);

pagoTemporal.setNumeroRecibo(
        "REC-TEMP-001"
);

pagoTemporal.setFechaPago(
        LocalDate.now()
);

pagoTemporal.setMontoPago(
        100.00
);

pagoTemporal.setSaldoRestante(
        2000.00
);

pagoTemporal.setTipoPago(
        "PAGO DE PRUEBA"
);

pagoTemporal.setObservaciones(
        "Pago temporal para probar eliminación"
);

pagoTemporal.setFechaRegistro(
        LocalDate.now()
);

// Registrar el pago temporal
boolean insertado =
        pagoDAO.insertar(
                pagoTemporal
        );

if (insertado) {

    System.out.println(
            "Pago temporal registrado correctamente."
    );

    // Buscar el pago temporal
    Pago pagoTemporalEncontrado = null;

    for (Pago pagoLista
            : pagoDAO.listar()) {

        if (pagoLista
                .getNumeroRecibo()
                .equals("REC-TEMP-001")) {

            pagoTemporalEncontrado =
                    pagoLista;

            break;
        }
    }

    if (pagoTemporalEncontrado != null) {

        int idTemporal =
                pagoTemporalEncontrado
                        .getIdPago();

        System.out.println(
                "ID del pago temporal: "
                + idTemporal
        );

        // Eliminar el pago temporal
        boolean eliminado =
                pagoDAO.eliminar(
                        idTemporal
                );

        if (eliminado) {

            System.out.println(
                    "Pago temporal eliminado "
                    + "correctamente."
            );

            // Verificar que ya no exista
            Pago verificacion =
                    pagoDAO.buscarPorId(
                            idTemporal
                    );

            if (verificacion == null) {

                System.out.println(
                        "Verificación exitosa: "
                        + "el pago ya no existe."
                );

            } else {

                System.out.println(
                        "Advertencia: el pago "
                        + "todavía existe."
                );
            }

        } else {

            System.out.println(
                    "No se pudo eliminar "
                    + "el pago temporal."
            );
        }

    } else {

        System.out.println(
                "No se encontró el pago "
                + "temporal."
        );
    }

} else {

    System.out.println(
            "No se pudo registrar "
            + "el pago temporal."
    );
}

System.out.println(
        "--------------------------------"
);

    }
    
}