package bo.edu.kity.conexion;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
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

    private static File resolverArchivoConfig() {
        File local = new File("config.properties");
        if (local.exists()) {
            return local;
        }
        try {
            File ubicacionJar = new File(
                    Conexion.class.getProtectionDomain().getCodeSource().getLocation().toURI()
            );
            File directorioJar = ubicacionJar.isFile() ? ubicacionJar.getParentFile() : ubicacionJar;
            File juntoAlJar = new File(directorioJar, "config.properties");
            if (juntoAlJar.exists()) {
                return juntoAlJar;
            }
        } catch (URISyntaxException ignored) {
        }
        return local;
    }

    private static void cargarConfiguracion() {
        if (configuracionCargada) {
            return;
        }

        Properties propiedades = new Properties();
        File archivoConfig = resolverArchivoConfig();

        try (InputStream archivo = new FileInputStream(archivoConfig)) {
            propiedades.load(archivo);

            url = propiedades.getProperty("db.url");
            usuario = propiedades.getProperty("db.usuario");
            password = propiedades.getProperty("db.password");

            if (url == null || url.isBlank()
                    || usuario == null || usuario.isBlank()
                    || password == null) {
                throw new IllegalStateException(
                        "El archivo config.properties no contiene una configuración válida."
                );
            }

            configuracionCargada = true;
            System.out.println("Configuración de base de datos cargada desde: " + archivoConfig.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("No se pudo leer config.properties en: " + archivoConfig.getAbsolutePath());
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
                conexion = DriverManager.getConnection(url, usuario, password);
                System.out.println("Conexión establecida correctamente.");
            }
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos.");
            e.printStackTrace();
        }
        return conexion;
    }

    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexión.");
            e.printStackTrace();
        }
    }
}