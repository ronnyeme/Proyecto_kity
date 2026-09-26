package bo.edu.kity.principal;

import java.time.LocalDate;
import java.util.List;

import bo.edu.kity.dao.UsuarioDAO;
import bo.edu.kity.modelo.Usuario;


public class PruebaUsuarioDAO {

    public static void main(String[] args) {

        // Crear un objeto Usuario
        Usuario usuario = new Usuario();

        usuario.setUsuario("admin");
        usuario.setContrasena("admin123");
        usuario.setNombres("Administrador");
        usuario.setApellidoPaterno("Kity");
        usuario.setApellidoMaterno(null);
        usuario.setTelefono("70000000");
        usuario.setCorreo("admin@kity.com");
        usuario.setEstado(true);
        usuario.setFechaRegistro(LocalDate.now());

        // Crear el DAO
        UsuarioDAO usuarioDAO = new UsuarioDAO();
/*
        // Insertar el usuario en MySQL
        boolean resultado = usuarioDAO.insertar(usuario);

        if (resultado) {
            System.out.println("--------------------------------");
            System.out.println("USUARIO REGISTRADO CORRECTAMENTE");
            System.out.println("--------------------------------");
        } else {
            System.out.println("--------------------------------");
            System.out.println("ERROR AL REGISTRAR EL USUARIO");
            System.out.println("--------------------------------");
        }
             
             // Buscar usuario por ID
        System.out.println();

        System.out.println("--------------------------------");
        System.out.println("BÚSQUEDA DE USUARIO");
        System.out.println("--------------------------------");

        Usuario usuarioEncontrado = usuarioDAO.buscarPorId(1);

        if (usuarioEncontrado != null) {

            System.out.println("Usuario encontrado:");

            System.out.println(
                    "ID: " + usuarioEncontrado.getIdUsuario()
            );

            System.out.println(
                    "Usuario: "
                    + usuarioEncontrado.getUsuario()
            );

            System.out.println(
                    "Nombres: "
                    + usuarioEncontrado.getNombres()
            );

            System.out.println(
                    "Apellido paterno: "
                    + usuarioEncontrado.getApellidoPaterno()
            );

            System.out.println(
                    "Apellido materno: "
                    + usuarioEncontrado.getApellidoMaterno()
            );

            System.out.println(
                    "Teléfono: "
                    + usuarioEncontrado.getTelefono()
            );

            System.out.println(
                    "Correo: "
                    + usuarioEncontrado.getCorreo()
            );

            System.out.println(
                    "Estado: "
                    + usuarioEncontrado.isEstado()
            );

            System.out.println(
                    "Fecha de registro: "
                    + usuarioEncontrado.getFechaRegistro()
            );

        } else {

            System.out.println(
                    "No se encontró ningún usuario con el ID 1."
            );
        }

        System.out.println("--------------------------------");
    */
   System.out.println();

System.out.println("--------------------------------");
System.out.println("ACTUALIZACIÓN DE USUARIO");
System.out.println("--------------------------------");

// Buscar el usuario con ID 1
Usuario usuarioActualizar = usuarioDAO.buscarPorId(1);

if (usuarioActualizar != null) {

    // Modificar algunos datos
    usuarioActualizar.setNombres("Administrador General");
    usuarioActualizar.setTelefono("71111111");
    usuarioActualizar.setCorreo("administrador@kity.com");

    // Ejecutar la actualización
    boolean actualizado = usuarioDAO.actualizar(usuarioActualizar);

    if (actualizado) {

        System.out.println(
                "Usuario actualizado correctamente."
        );

    } else {

        System.out.println(
                "No se pudo actualizar el usuario."
        );
    }

} else {

    System.out.println(
            "No se encontró el usuario con ID 1."
    );
}

System.out.println("--------------------------------");
   System.out.println();

System.out.println("--------------------------------");
System.out.println("LISTA DE USUARIOS");
System.out.println("--------------------------------");

List<Usuario> listaUsuarios = usuarioDAO.listar();

if (listaUsuarios.isEmpty()) {

    System.out.println("No existen usuarios registrados.");

} else {

    for (Usuario usuarioLista : listaUsuarios) {

        System.out.println(
                "ID: " + usuarioLista.getIdUsuario()
        );

        System.out.println(
                "Usuario: " + usuarioLista.getUsuario()
        );

       String nombreCompleto = usuarioLista.getNombres()
        + " "
        + usuarioLista.getApellidoPaterno();

if (usuarioLista.getApellidoMaterno() != null
        && !usuarioLista.getApellidoMaterno().isBlank()) {

    nombreCompleto += " "
            + usuarioLista.getApellidoMaterno();
}

System.out.println(
        "Nombre completo: " + nombreCompleto
);

        System.out.println(
                "Teléfono: "
                + usuarioLista.getTelefono()
        );

        System.out.println(
                "Correo: "
                + usuarioLista.getCorreo()
        );

        System.out.println(
                "Estado: "
                + usuarioLista.isEstado()
        );

        System.out.println(
                "Fecha de registro: "
                + usuarioLista.getFechaRegistro()
        );

        System.out.println("--------------------------------");
    }
}
System.out.println();

System.out.println("--------------------------------");
System.out.println("PRUEBA DE ELIMINACIÓN");
System.out.println("--------------------------------");

// Crear un usuario temporal
Usuario usuarioTemporal = new Usuario();

usuarioTemporal.setUsuario("usuario_temporal");
usuarioTemporal.setContrasena("temporal123");
usuarioTemporal.setNombres("Usuario");
usuarioTemporal.setApellidoPaterno("Temporal");
usuarioTemporal.setApellidoMaterno(null);
usuarioTemporal.setTelefono("72222222");
usuarioTemporal.setCorreo("temporal@kity.com");
usuarioTemporal.setEstado(true);
usuarioTemporal.setFechaRegistro(LocalDate.now());

// Insertar el usuario temporal
boolean insertado = usuarioDAO.insertar(usuarioTemporal);

if (insertado) {

    System.out.println(
            "Usuario temporal registrado correctamente."
    );

    // Buscar el usuario temporal para obtener su ID
    Usuario usuarioEncontrado = null;

    for (Usuario usuarioLista : usuarioDAO.listar()) {

        if (usuarioLista.getUsuario()
                .equals("usuario_temporal")) {

            usuarioEncontrado = usuarioLista;
            break;
        }
    }

    if (usuarioEncontrado != null) {

        int idTemporal =
                usuarioEncontrado.getIdUsuario();

        System.out.println(
                "ID del usuario temporal: "
                + idTemporal
        );

        // Eliminar el usuario temporal
        boolean eliminado =
                usuarioDAO.eliminar(idTemporal);

        if (eliminado) {

            System.out.println(
                    "Usuario temporal eliminado correctamente."
            );

        } else {

            System.out.println(
                    "No se pudo eliminar el usuario temporal."
            );
        }

    } else {

        System.out.println(
                "No se encontró el usuario temporal."
        );
    }

} else {

    System.out.println(
            "No se pudo registrar el usuario temporal."
    );
}

System.out.println("--------------------------------");
    }
 
    }