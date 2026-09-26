package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import bo.edu.kity.conexion.Conexion;

public class DashboardDAO {

    private final Connection conexion;

    public DashboardDAO() {
        conexion = Conexion.getConexion();
    }

    // =====================================================
    // PRÉSTAMOS ACTIVOS
    // =====================================================

    public int contarPrestamosActivos() {

        String sql =
                "SELECT COUNT(*) AS total "
                + "FROM prestamo "
                + "WHERE estado = 'ACTIVO'";

        return obtenerEntero(sql);
    }

    // =====================================================
    // PRÉSTAMOS VENCIDOS
    // =====================================================

    public int contarPrestamosVencidos() {

        String sql =
                "SELECT COUNT(*) AS total "
                + "FROM prestamo "
                + "WHERE estado = 'VENCIDO'";

        return obtenerEntero(sql);
    }

    // =====================================================
    // CAPITAL PENDIENTE
    // =====================================================

    public double obtenerCapitalPendiente() {

        String sql =
                "SELECT COALESCE(SUM(saldo_pendiente), 0) AS total "
                + "FROM prestamo "
                + "WHERE estado IN ('ACTIVO', 'VENCIDO')";

        return obtenerDouble(sql);
    }

    // =====================================================
    // INTERÉS PENDIENTE
    // =====================================================

    public double obtenerInteresPendiente() {

        String sql =
                "SELECT COALESCE(SUM(interes_pendiente), 0) AS total "
                + "FROM prestamo "
                + "WHERE estado IN ('ACTIVO', 'VENCIDO')";

        return obtenerDouble(sql);
    }

    // =====================================================
    // GARANTÍAS EMPEÑADAS
    // =====================================================

    public int contarGarantiasEmpenadas() {

        String sql =
                "SELECT COUNT(*) AS total "
                + "FROM garantia "
                + "WHERE estado = 'EMPEÑADA'";

        return obtenerEntero(sql);
    }

    // =====================================================
    // GARANTÍAS LIBERADAS
    // =====================================================

    public int contarGarantiasLiberadas() {

        String sql =
                "SELECT COUNT(*) AS total "
                + "FROM garantia "
                + "WHERE estado = 'LIBERADA'";

        return obtenerEntero(sql);
    }

    // =====================================================
    // CLIENTES ACTIVOS
    // =====================================================

    public int contarClientesActivos() {

        String sql =
                "SELECT COUNT(*) AS total "
                + "FROM cliente "
                + "WHERE estado = 1";

        return obtenerEntero(sql);
    }

    // =====================================================
    // PAGOS DE HOY
    // =====================================================

    public int contarPagosHoy() {

        String sql =
                "SELECT COUNT(*) AS total "
                + "FROM pago "
                + "WHERE fecha_pago = CURDATE()";

        return obtenerEntero(sql);
    }

    // =====================================================
    // MONTO COBRADO HOY
    // =====================================================

    public double obtenerMontoCobradoHoy() {

        String sql =
                "SELECT COALESCE(SUM(monto_pago), 0) AS total "
                + "FROM pago "
                + "WHERE fecha_pago = CURDATE()";

        return obtenerDouble(sql);
    }

    // =====================================================
    // TOTAL DE PRÉSTAMOS
    // =====================================================

    public int contarPrestamosTotales() {

        String sql =
                "SELECT COUNT(*) AS total "
                + "FROM prestamo";

        return obtenerEntero(sql);
    }

    // =====================================================
    // MÉTODO AUXILIAR ENTERO
    // =====================================================

    private int obtenerEntero(
            String sql
    ) {

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql);

                ResultSet resultado =
                        sentencia.executeQuery()
        ) {

            if (resultado.next()) {

                return resultado.getInt(
                        "total"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al obtener indicador del dashboard."
            );

            e.printStackTrace();
        }

        return 0;
    }

    // =====================================================
    // MÉTODO AUXILIAR DOUBLE
    // =====================================================

    private double obtenerDouble(
            String sql
    ) {

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql);

                ResultSet resultado =
                        sentencia.executeQuery()
        ) {

            if (resultado.next()) {

                return resultado.getDouble(
                        "total"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al obtener indicador monetario "
                            + "del dashboard."
            );

            e.printStackTrace();
        }

        return 0;
    }
}