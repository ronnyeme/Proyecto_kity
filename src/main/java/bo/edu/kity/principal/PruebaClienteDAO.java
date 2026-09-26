package bo.edu.kity.principal;

import java.time.LocalDate;
import java.util.List;

import bo.edu.kity.dao.ClienteDAO;
import bo.edu.kity.modelo.Cliente;

public class PruebaClienteDAO {

    public static void main(String[] args) {
/*
        // Crear el objeto Cliente
        Cliente cliente = new Cliente();

        cliente.setCi("12345678");
        cliente.setNombres("Juan Carlos");
        cliente.setApellidoPaterno("Pérez");
        cliente.setApellidoMaterno("Gómez");
        cliente.setTelefono("71234567");
        cliente.setDireccion("Zona Central, Potosí");
        cliente.setCorreo("juan.perez@gmail.com");
        cliente.setEstado(true);
        cliente.setFechaRegistro(LocalDate.now());
*/
        // Crear el DAO
        ClienteDAO clienteDAO = new ClienteDAO();
/*
        // Insertar el cliente
        boolean resultado = clienteDAO.insertar(cliente);

        if (resultado) {

            System.out.println("--------------------------------");
            System.out.println("CLIENTE REGISTRADO CORRECTAMENTE");
            System.out.println("--------------------------------");

        } else {

            System.out.println("--------------------------------");
            System.out.println("ERROR AL REGISTRAR EL CLIENTE");
            System.out.println("--------------------------------");
        }
        */
    System.out.println();

System.out.println("--------------------------------");
System.out.println("BÚSQUEDA DE CLIENTE");
System.out.println("--------------------------------");

Cliente clienteEncontrado = clienteDAO.buscarPorId(1);

if (clienteEncontrado != null) {

    System.out.println("Cliente encontrado:");

    System.out.println(
            "ID: " + clienteEncontrado.getIdCliente()
    );

    System.out.println(
            "CI: " + clienteEncontrado.getCi()
    );

    System.out.println(
            "Nombre completo: "
            + clienteEncontrado.obtenerNombreCompleto()
    );

    System.out.println(
            "Teléfono: "
            + clienteEncontrado.getTelefono()
    );

    System.out.println(
            "Dirección: "
            + clienteEncontrado.getDireccion()
    );

    System.out.println(
            "Correo: "
            + clienteEncontrado.getCorreo()
    );

    System.out.println(
            "Estado: "
            + clienteEncontrado.isEstado()
    );

    System.out.println(
            "Fecha de registro: "
            + clienteEncontrado.getFechaRegistro()
    );

} else {

    System.out.println(
            "No se encontró ningún cliente con el ID 1."
    );
}

System.out.println("--------------------------------");
 System.out.println();

System.out.println("--------------------------------");
System.out.println("ACTUALIZACIÓN DE CLIENTE");
System.out.println("--------------------------------");

// Buscar el cliente con ID 1
Cliente clienteActualizar = clienteDAO.buscarPorId(1);

if (clienteActualizar != null) {

    // Modificar algunos datos
    clienteActualizar.setTelefono("76543210");
    clienteActualizar.setDireccion("Zona San Martín, Potosí");
    clienteActualizar.setCorreo("juan.carlos@kity.com");

    // Ejecutar la actualización
    boolean actualizado = clienteDAO.actualizar(clienteActualizar);

    if (actualizado) {

        System.out.println(
                "Cliente actualizado correctamente."
        );

    } else {

        System.out.println(
                "No se pudo actualizar el cliente."
        );
    }

} else {

    System.out.println(
            "No se encontró el cliente con ID 1."
    );
}

System.out.println("--------------------------------");
System.out.println();

System.out.println("--------------------------------");
System.out.println("LISTA DE CLIENTES");
System.out.println("--------------------------------");



List<Cliente> listaClientes = clienteDAO.listar();

if (listaClientes.isEmpty()) {

    System.out.println(
            "No existen clientes registrados."
    );

} else {

    for (Cliente clienteLista : listaClientes) {

        System.out.println(
                "ID: "
                + clienteLista.getIdCliente()
        );

        System.out.println(
                "CI: "
                + clienteLista.getCi()
        );

        System.out.println(
                "Nombre completo: "
                + clienteLista.obtenerNombreCompleto()
        );

        System.out.println(
                "Teléfono: "
                + clienteLista.getTelefono()
        );

        System.out.println(
                "Dirección: "
                + clienteLista.getDireccion()
        );

        System.out.println(
                "Correo: "
                + clienteLista.getCorreo()
        );

        System.out.println(
                "Estado: "
                + clienteLista.isEstado()
        );

        System.out.println(
                "Fecha de registro: "
                + clienteLista.getFechaRegistro()
        );

        System.out.println("--------------------------------");
    }
}
System.out.println();

System.out.println("--------------------------------");
System.out.println("PRUEBA DE ELIMINACIÓN");
System.out.println("--------------------------------");

// Crear un cliente temporal
Cliente clienteTemporal = new Cliente();

clienteTemporal.setCi("99999999");
clienteTemporal.setNombres("Cliente");
clienteTemporal.setApellidoPaterno("Temporal");
clienteTemporal.setApellidoMaterno(null);
clienteTemporal.setTelefono("70000001");
clienteTemporal.setDireccion("Dirección temporal");
clienteTemporal.setCorreo("temporal@kity.com");
clienteTemporal.setEstado(true);
clienteTemporal.setFechaRegistro(LocalDate.now());

// Insertar el cliente temporal
boolean insertado = clienteDAO.insertar(clienteTemporal);

if (insertado) {

    System.out.println(
            "Cliente temporal registrado correctamente."
    );

    // Buscar el cliente temporal para obtener su ID
    Cliente clienteTemporalEncontrado = null;

    List<Cliente> clientes =
            clienteDAO.listar();

    for (Cliente clienteLista : clientes) {

        if (clienteLista.getCi().equals("99999999")) {

            clienteTemporalEncontrado =
                    clienteLista;

            break;
        }
    }

    if (clienteTemporalEncontrado != null) {

        int idTemporal =
                clienteTemporalEncontrado.getIdCliente();

        System.out.println(
                "ID del cliente temporal: "
                + idTemporal
        );

        // Eliminar el cliente temporal
        boolean eliminado =
                clienteDAO.eliminar(idTemporal);

        if (eliminado) {

            System.out.println(
                    "Cliente temporal eliminado correctamente."
            );

            // Verificar que el cliente ya no exista
            Cliente verificacion =
                    clienteDAO.buscarPorId(idTemporal);

            if (verificacion == null) {

                System.out.println(
                        "Verificación exitosa: "
                        + "el cliente ya no existe."
                );

            } else {

                System.out.println(
                        "Advertencia: el cliente "
                        + "todavía existe."
                );
            }

        } else {

            System.out.println(
                    "No se pudo eliminar "
                    + "el cliente temporal."
            );
        }

    } else {

        System.out.println(
                "No se encontró el cliente temporal "
                + "después de registrarlo."
        );
    }

} else {

    System.out.println(
            "No se pudo registrar "
            + "el cliente temporal."
    );
}

System.out.println("--------------------------------");
}

    

}