package bo.edu.kity.principal;

import java.time.LocalDate;
import java.util.List;

import bo.edu.kity.dao.GarantiaDAO;
import bo.edu.kity.modelo.Garantia;
public class PruebaGarantiaDAO {

    public static void main(String[] args) {

      /*  // Crear el objeto Garantia
        Garantia garantia = new Garantia();

        garantia.setCodigoGarantia("GAR-001");
        garantia.setTipo("Teléfono celular");
        garantia.setDescripcion(
                "Teléfono celular en buen estado"
        );
        garantia.setMarca("Samsung");
        garantia.setModelo("Galaxy A55");
        garantia.setSerie("SN-GALAXY-A55-001");
        garantia.setColor("Azul");
        garantia.setValorEstimado(3500.00);
        garantia.setObservaciones(
                "Equipo con cargador original"
        );
        garantia.setEstado("DISPONIBLE");
        garantia.setFechaRegistro(LocalDate.now());
*/
        // Crear el DAO
        GarantiaDAO garantiaDAO =
                new GarantiaDAO();/*

        // Insertar la garantía
        boolean resultado =
                garantiaDAO.insertar(garantia);

        System.out.println();

        System.out.println("--------------------------------");
        System.out.println("REGISTRO DE GARANTÍA");
        System.out.println("--------------------------------");

        if (resultado) {

            System.out.println(
                    "Garantía registrada correctamente."
            );

        } else {

            System.out.println(
                    "No se pudo registrar la garantía."
            );
        }

        System.out.println("--------------------------------");
        */
System.out.println();

System.out.println("--------------------------------");
System.out.println("BÚSQUEDA DE GARANTÍA");
System.out.println("--------------------------------");

Garantia garantiaEncontrada =
        garantiaDAO.buscarPorId(1);

if (garantiaEncontrada != null) {

    System.out.println("Garantía encontrada:");

    System.out.println(
            "ID: "
            + garantiaEncontrada.getIdGarantia()
    );

    System.out.println(
            "Código: "
            + garantiaEncontrada.getCodigoGarantia()
    );

    System.out.println(
            "Tipo: "
            + garantiaEncontrada.getTipo()
    );

    System.out.println(
            "Descripción: "
            + garantiaEncontrada.getDescripcion()
    );

    System.out.println(
            "Marca: "
            + garantiaEncontrada.getMarca()
    );

    System.out.println(
            "Modelo: "
            + garantiaEncontrada.getModelo()
    );

    System.out.println(
            "Serie: "
            + garantiaEncontrada.getSerie()
    );

    System.out.println(
            "Color: "
            + garantiaEncontrada.getColor()
    );

    System.out.println(
            "Valor estimado: Bs. "
            + garantiaEncontrada.getValorEstimado()
    );

    System.out.println(
            "Observaciones: "
            + garantiaEncontrada.getObservaciones()
    );

    System.out.println(
            "Estado: "
            + garantiaEncontrada.getEstado()
    );

    System.out.println(
            "Fecha de registro: "
            + garantiaEncontrada.getFechaRegistro()
    );

} else {

    System.out.println(
            "No se encontró la garantía con el ID 1."
    );
}

System.out.println("--------------------------------");    

System.out.println();

System.out.println("--------------------------------");
System.out.println("ACTUALIZACIÓN DE GARANTÍA");
System.out.println("--------------------------------");

// Buscar la garantía con ID 1
Garantia garantiaActualizar =
        garantiaDAO.buscarPorId(1);

if (garantiaActualizar != null) {

    // Modificar algunos datos
    garantiaActualizar.setColor("Negro");

    garantiaActualizar.setValorEstimado(
            3800.00
    );

    garantiaActualizar.setObservaciones(
            "Equipo actualizado, con cargador "
            + "original y caja"
    );

    // Ejecutar la actualización
    boolean actualizado =
            garantiaDAO.actualizar(
                    garantiaActualizar
            );

    if (actualizado) {

        System.out.println(
                "Garantía actualizada correctamente."
        );

    } else {

        System.out.println(
                "No se pudo actualizar la garantía."
        );
    }

} else {

    System.out.println(
            "No se encontró la garantía con ID 1."
    );
}

System.out.println("--------------------------------");


System.out.println();

System.out.println("--------------------------------");
System.out.println("LISTA DE GARANTÍAS");
System.out.println("--------------------------------");

List<Garantia> listaGarantias =
        garantiaDAO.listar();

if (listaGarantias.isEmpty()) {

    System.out.println(
            "No existen garantías registradas."
    );

} else {

    for (Garantia garantiaLista : listaGarantias) {

        System.out.println(
                "ID: "
                + garantiaLista.getIdGarantia()
        );

        System.out.println(
                "Código: "
                + garantiaLista.getCodigoGarantia()
        );

        System.out.println(
                "Tipo: "
                + garantiaLista.getTipo()
        );

        System.out.println(
                "Descripción: "
                + garantiaLista.getDescripcion()
        );

        System.out.println(
                "Marca: "
                + garantiaLista.getMarca()
        );

        System.out.println(
                "Modelo: "
                + garantiaLista.getModelo()
        );

        System.out.println(
                "Serie: "
                + garantiaLista.getSerie()
        );

        System.out.println(
                "Color: "
                + garantiaLista.getColor()
        );

        System.out.println(
                "Valor estimado: Bs. "
                + garantiaLista.getValorEstimado()
        );

        System.out.println(
                "Observaciones: "
                + garantiaLista.getObservaciones()
        );

        System.out.println(
                "Estado: "
                + garantiaLista.getEstado()
        );

        System.out.println(
                "Fecha de registro: "
                + garantiaLista.getFechaRegistro()
        );

        System.out.println("--------------------------------");
    }
}
System.out.println();

System.out.println("--------------------------------");
System.out.println("PRUEBA DE ELIMINACIÓN");
System.out.println("--------------------------------");

// Crear una garantía temporal
Garantia garantiaTemporal = new Garantia();

garantiaTemporal.setCodigoGarantia(
        "GAR-TEMP-001"
);

garantiaTemporal.setTipo(
        "Objeto temporal"
);

garantiaTemporal.setDescripcion(
        "Garantía creada solamente para "
        + "probar la eliminación"
);

garantiaTemporal.setMarca(
        "Marca temporal"
);

garantiaTemporal.setModelo(
        "Modelo temporal"
);

garantiaTemporal.setSerie(
        "SERIE-TEMP-001"
);

garantiaTemporal.setColor(
        "Gris"
);

garantiaTemporal.setValorEstimado(
        1000.00
);

garantiaTemporal.setObservaciones(
        "Registro temporal de prueba"
);

garantiaTemporal.setEstado(
        "DISPONIBLE"
);

garantiaTemporal.setFechaRegistro(
        LocalDate.now()
);

// Insertar la garantía temporal
boolean insertado =
        garantiaDAO.insertar(
                garantiaTemporal
        );

if (insertado) {

    System.out.println(
            "Garantía temporal registrada "
            + "correctamente."
    );

    // Buscar la garantía temporal
    Garantia garantiaTemporalEncontrada = null;

    for (Garantia garantiaLista
            : garantiaDAO.listar()) {

        if (garantiaLista
                .getCodigoGarantia()
                .equals("GAR-TEMP-001")) {

            garantiaTemporalEncontrada =
                    garantiaLista;

            break;
        }
    }

    if (garantiaTemporalEncontrada != null) {

        int idTemporal =
                garantiaTemporalEncontrada
                        .getIdGarantia();

        System.out.println(
                "ID de la garantía temporal: "
                + idTemporal
        );

        // Eliminar la garantía temporal
        boolean eliminado =
                garantiaDAO.eliminar(
                        idTemporal
                );

        if (eliminado) {

            System.out.println(
                    "Garantía temporal eliminada "
                    + "correctamente."
            );

            // Verificar que ya no exista
            Garantia verificacion =
                    garantiaDAO.buscarPorId(
                            idTemporal
                    );

            if (verificacion == null) {

                System.out.println(
                        "Verificación exitosa: "
                        + "la garantía ya no existe."
                );

            } else {

                System.out.println(
                        "Advertencia: la garantía "
                        + "todavía existe."
                );
            }

        } else {

            System.out.println(
                    "No se pudo eliminar la "
                    + "garantía temporal."
            );
        }

    } else {

        System.out.println(
                "No se encontró la garantía "
                + "temporal."
        );
    }

} else {

    System.out.println(
            "No se pudo registrar la "
            + "garantía temporal."
    );
}

System.out.println("--------------------------------");
}
}