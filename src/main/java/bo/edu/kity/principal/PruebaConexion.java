package bo.edu.kity.principal;

import java.sql.Connection;

import bo.edu.kity.conexion.Conexion;

public class PruebaConexion {

    public static void main(String[] args) {

        Connection cn = Conexion.getConexion();

        if (cn != null) {
            System.out.println("--------------------------------");
            System.out.println("CONEXIÓN EXITOSA");
            System.out.println("Base de datos: bd_kity");
            System.out.println("--------------------------------");
        } else {
            System.out.println("--------------------------------");
            System.out.println("ERROR AL CONECTAR");
            System.out.println("--------------------------------");
        }

        Conexion.cerrarConexion();

    }

}