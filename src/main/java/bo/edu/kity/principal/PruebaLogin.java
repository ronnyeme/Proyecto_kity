package bo.edu.kity.principal;

import bo.edu.kity.dao.UsuarioDAO;
import bo.edu.kity.modelo.Usuario;

public class PruebaLogin {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO =
                new UsuarioDAO();

        System.out.println();

        System.out.println("--------------------------------");
        System.out.println("PRUEBA DE LOGIN");
        System.out.println("--------------------------------");

        String usuario = "admin";
        String contrasena = "admin123";
        Usuario usuarioEncontrado =
                usuarioDAO.autenticar(
                        usuario,
                        contrasena
                );

        if (usuarioEncontrado != null) {

            System.out.println(
                    "Inicio de sesión correcto."
            );

            System.out.println(
                    "Bienvenido: "
                    + usuarioEncontrado.obtenerNombreCompleto()
            );

            System.out.println(
                    "Usuario: "
                    + usuarioEncontrado.getUsuario()
            );

        } else {

            System.out.println(
                    "Usuario o contraseña incorrectos."
            );
        }

        System.out.println("--------------------------------");
    }
}