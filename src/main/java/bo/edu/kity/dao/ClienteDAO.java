package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Cliente;

public class ClienteDAO {

    private Connection conexion;

    public ClienteDAO() {
        conexion = Conexion.getConexion();
    }

    public boolean insertar(Cliente cliente) {

        String sql = "INSERT INTO cliente "
                + "(ci, nombres, apellido_paterno, apellido_materno, "
                + "telefono, direccion, correo, estado, fecha_registro) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setString(1, cliente.getCi());
            sentencia.setString(2, cliente.getNombres());
            sentencia.setString(3, cliente.getApellidoPaterno());
            sentencia.setString(4, cliente.getApellidoMaterno());
            sentencia.setString(5, cliente.getTelefono());
            sentencia.setString(6, cliente.getDireccion());
            sentencia.setString(7, cliente.getCorreo());
            sentencia.setBoolean(8, cliente.isEstado());

            sentencia.setDate(
                    9,
                    java.sql.Date.valueOf(
                            cliente.getFechaRegistro()
                    )
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al insertar el cliente."
            );

            e.printStackTrace();

            return false;
        }
    }

    public Cliente buscarPorId(
            int idCliente
    ) {

        String sql =
                "SELECT * FROM cliente WHERE id_cliente = ?";

        Cliente cliente =
                null;

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setInt(
                    1,
                    idCliente
            );

            ResultSet resultado =
                    sentencia.executeQuery();

            if (resultado.next()) {

                cliente =
                        new Cliente();

                cliente.setIdCliente(
                        resultado.getInt("id_cliente")
                );

                cliente.setCi(
                        resultado.getString("ci")
                );

                cliente.setNombres(
                        resultado.getString("nombres")
                );

                cliente.setApellidoPaterno(
                        resultado.getString("apellido_paterno")
                );

                cliente.setApellidoMaterno(
                        resultado.getString("apellido_materno")
                );

                cliente.setTelefono(
                        resultado.getString("telefono")
                );

                cliente.setDireccion(
                        resultado.getString("direccion")
                );

                cliente.setCorreo(
                        resultado.getString("correo")
                );

                cliente.setEstado(
                        resultado.getBoolean("estado")
                );

                cliente.setFechaRegistro(
                        resultado.getDate("fecha_registro")
                                .toLocalDate()
                );
            }

            resultado.close();
            sentencia.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error al buscar el cliente."
            );

            e.printStackTrace();
        }

        return cliente;
    }

    public List<Cliente> listar() {

        String sql =
                "SELECT * FROM cliente";

        List<Cliente> listaClientes =
                new ArrayList<>();

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            ResultSet resultado =
                    sentencia.executeQuery();

            while (resultado.next()) {

                Cliente cliente =
                        new Cliente();

                cliente.setIdCliente(
                        resultado.getInt("id_cliente")
                );

                cliente.setCi(
                        resultado.getString("ci")
                );

                cliente.setNombres(
                        resultado.getString("nombres")
                );

                cliente.setApellidoPaterno(
                        resultado.getString("apellido_paterno")
                );

                cliente.setApellidoMaterno(
                        resultado.getString("apellido_materno")
                );

                cliente.setTelefono(
                        resultado.getString("telefono")
                );

                cliente.setDireccion(
                        resultado.getString("direccion")
                );

                cliente.setCorreo(
                        resultado.getString("correo")
                );

                cliente.setEstado(
                        resultado.getBoolean("estado")
                );

                cliente.setFechaRegistro(
                        resultado.getDate("fecha_registro")
                                .toLocalDate()
                );

                listaClientes.add(
                        cliente
                );
            }

            resultado.close();
            sentencia.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar los clientes."
            );

            e.printStackTrace();
        }

        return listaClientes;
    }

    // =====================================================
    // VERIFICAR PRÉSTAMOS PENDIENTES
    // =====================================================

    public boolean tienePrestamosPendientes(
            int idCliente
    ) {

        String sql = """
                SELECT COUNT(*) AS total
                FROM prestamo
                WHERE id_cliente = ?
                  AND estado IN ('ACTIVO', 'VENCIDO')
                  AND saldo_pendiente > 0
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql)
        ) {

            sentencia.setInt(
                    1,
                    idCliente
            );

            try (
                    ResultSet resultado =
                            sentencia.executeQuery()
            ) {

                return resultado.next()
                        && resultado.getInt("total") > 0;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al verificar préstamos pendientes."
            );

            e.printStackTrace();

            // Seguridad: ante un error, no permitir inactivar.
            return true;
        }
    }

    public int contarPrestamosPendientes(
            int idCliente
    ) {

        String sql = """
                SELECT COUNT(*) AS total
                FROM prestamo
                WHERE id_cliente = ?
                  AND estado IN ('ACTIVO', 'VENCIDO')
                  AND saldo_pendiente > 0
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql)
        ) {

            sentencia.setInt(
                    1,
                    idCliente
            );

            try (
                    ResultSet resultado =
                            sentencia.executeQuery()
            ) {

                if (resultado.next()) {
                    return resultado.getInt("total");
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al contar préstamos pendientes."
            );

            e.printStackTrace();
        }

        return 0;
    }

    public boolean actualizar(
            Cliente cliente
    ) {

        // Protección adicional a nivel DAO.
        if (
                !cliente.isEstado()
                && tienePrestamosPendientes(
                        cliente.getIdCliente()
                )
        ) {

            return false;
        }

        String sql = "UPDATE cliente SET "
                + "ci = ?, "
                + "nombres = ?, "
                + "apellido_paterno = ?, "
                + "apellido_materno = ?, "
                + "telefono = ?, "
                + "direccion = ?, "
                + "correo = ?, "
                + "estado = ?, "
                + "fecha_registro = ? "
                + "WHERE id_cliente = ?";

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setString(1, cliente.getCi());
            sentencia.setString(2, cliente.getNombres());
            sentencia.setString(3, cliente.getApellidoPaterno());
            sentencia.setString(4, cliente.getApellidoMaterno());
            sentencia.setString(5, cliente.getTelefono());
            sentencia.setString(6, cliente.getDireccion());
            sentencia.setString(7, cliente.getCorreo());
            sentencia.setBoolean(8, cliente.isEstado());

            sentencia.setDate(
                    9,
                    java.sql.Date.valueOf(
                            cliente.getFechaRegistro()
                    )
            );

            sentencia.setInt(
                    10,
                    cliente.getIdCliente()
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar el cliente."
            );

            e.printStackTrace();

            return false;
        }
    }

    public boolean eliminar(
            int idCliente
    ) {

        String sql =
                "DELETE FROM cliente WHERE id_cliente = ?";

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

            sentencia.setInt(
                    1,
                    idCliente
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al eliminar el cliente."
            );

            e.printStackTrace();

            return false;
        }
    }
}