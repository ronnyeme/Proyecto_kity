package bo.edu.kity.conexion;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexion {

    private static Connection conexion;

    private static String url;
    private static String usuario;
    private static String password;

    private static boolean configuracionCargada = false;

    private static void cargarConfiguracion() {

        if (configuracionCargada) {
            return;
        }

        Properties propiedades = new Properties();

        try (FileInputStream archivo =
                     new FileInputStream("config.properties")) {

            propiedades.load(archivo);

            url = propiedades.getProperty("db.url");
            usuario = propiedades.getProperty("db.usuario");
            password = propiedades.getProperty("db.password");

            if (url == null || url.isBlank()
                    || usuario == null || usuario.isBlank()
                    || password == null) {

                throw new IllegalStateException(
                        "El archivo config.properties "
                                + "no contiene una configuración válida."
                );
            }

            configuracionCargada = true;

            System.out.println(
                    "Configuración de base de datos cargada."
            );

        } catch (IOException e) {

            System.out.println(
                    "No se pudo leer config.properties."
            );

            e.printStackTrace();
        }
    }

    public static Connection getConexion() {

        try {

            cargarConfiguracion();

            if (!configuracionCargada) {
                return null;
            }

            if (conexion == null || conexion.isClosed()) {

                conexion = DriverManager.getConnection(
                        url,
                        usuario,
                        password
                );

                System.out.println(
                        "Conexión establecida correctamente."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al conectar con la base de datos."
            );

            e.printStackTrace();
        }

        return conexion;
    }

    public static void cerrarConexion() {

        try {

            if (conexion != null && !conexion.isClosed()) {

                conexion.close();

                System.out.println(
                        "Conexión cerrada correctamente."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al cerrar la conexión."
            );

            e.printStackTrace();
        }
    }
}