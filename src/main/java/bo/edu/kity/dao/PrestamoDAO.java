package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Prestamo;

public class PrestamoDAO {

    private Connection conexion;
    private String ultimoError;

    public PrestamoDAO() {
        conexion = Conexion.getConexion();
    }

    public String getUltimoError() {
        return ultimoError;
    }

    // =====================================================
    // GENERAR SIGUIENTE CÓDIGO DE PRÉSTAMO
    // =====================================================

    public String generarSiguienteCodigo() {

        String sql = """
                SELECT COALESCE(
                    MAX(
                        CAST(
                            SUBSTRING(
                                codigo_prestamo,
                                5
                            )
                            AS UNSIGNED
                        )
                    ),
                    0
                ) + 1 AS siguiente
                FROM prestamo
                WHERE codigo_prestamo LIKE 'PRE-%'
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(
                                sql
                        );

                ResultSet resultado =
                        sentencia.executeQuery()
        ) {

            if (resultado.next()) {

                int siguiente =
                        resultado.getInt(
                                "siguiente"
                        );

                return String.format(
                        "PRE-%04d",
                        siguiente
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al generar "
                            + "el código del préstamo."
            );

            e.printStackTrace();
        }

        return null;
    }

    // =====================================================
    // INSERTAR
    // =====================================================

    public boolean insertar(
            Prestamo prestamo
    ) {
        ultimoError = null;

        String sql = """
                INSERT INTO prestamo (
                    id_cliente,
                    id_usuario,
                    id_garantia,
                    codigo_prestamo,
                    monto_prestamo,
                    tasa_interes,
                    plazo,
                    fecha_prestamo,
                    fecha_vencimiento,
                    saldo_pendiente,
                    interes_pendiente,
                    observaciones,
                    estado,
                    fecha_registro
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(
                                sql
                        )
        ) {

            sentencia.setInt(
                    1,
                    prestamo.getIdCliente()
            );

            sentencia.setInt(
                    2,
                    prestamo.getIdUsuario()
            );

            sentencia.setInt(
                    3,
                    prestamo.getIdGarantia()
            );

            sentencia.setString(
                    4,
                    prestamo.getCodigoPrestamo()
            );

            sentencia.setDouble(
                    5,
                    prestamo.getMontoPrestamo()
            );

            sentencia.setDouble(
                    6,
                    prestamo.getTasaInteres()
            );

            sentencia.setInt(
                    7,
                    prestamo.getPlazo()
            );

            sentencia.setDate(
                    8,
                    Date.valueOf(
                            prestamo.getFechaPrestamo()
                    )
            );

            sentencia.setDate(
                    9,
                    Date.valueOf(
                            prestamo.getFechaVencimiento()
                    )
            );

            sentencia.setDouble(
                    10,
                    prestamo.getSaldoPendiente()
            );

            sentencia.setDouble(
                    11,
                    prestamo.getInteresPendiente()
            );

            sentencia.setString(
                    12,
                    prestamo.getObservaciones()
            );

            sentencia.setString(
                    13,
                    prestamo.getEstado()
            );

            sentencia.setDate(
                    14,
                    Date.valueOf(
                            prestamo.getFechaRegistro()
                    )
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {
            if ("45000".equals(e.getSQLState())) {
                ultimoError = e.getMessage();
            } else {
                ultimoError = null;
            }

            System.out.println(
                    "Error al insertar el préstamo."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // BUSCAR POR ID
    // =====================================================

    public Prestamo buscarPorId(
            int idPrestamo
    ) {

        String sql = """
                SELECT *
                FROM prestamo
                WHERE id_prestamo = ?
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(
                                sql
                        )
        ) {

            sentencia.setInt(
                    1,
                    idPrestamo
            );

            try (
                    ResultSet resultado =
                            sentencia.executeQuery()
            ) {

                if (resultado.next()) {

                    Prestamo prestamo =
                            new Prestamo();

                    prestamo.setIdPrestamo(
                            resultado.getInt(
                                    "id_prestamo"
                            )
                    );

                    prestamo.setIdCliente(
                            resultado.getInt(
                                    "id_cliente"
                            )
                    );

                    prestamo.setIdUsuario(
                            resultado.getInt(
                                    "id_usuario"
                            )
                    );

                    prestamo.setIdGarantia(
                            resultado.getInt(
                                    "id_garantia"
                            )
                    );

                    prestamo.setCodigoPrestamo(
                            resultado.getString(
                                    "codigo_prestamo"
                            )
                    );

                    prestamo.setMontoPrestamo(
                            resultado.getDouble(
                                    "monto_prestamo"
                            )
                    );

                    prestamo.setTasaInteres(
                            resultado.getDouble(
                                    "tasa_interes"
                            )
                    );

                    prestamo.setPlazo(
                            resultado.getInt(
                                    "plazo"
                            )
                    );

                    prestamo.setFechaPrestamo(
                            resultado
                                    .getDate(
                                            "fecha_prestamo"
                                    )
                                    .toLocalDate()
                    );

                    prestamo.setFechaVencimiento(
                            resultado
                                    .getDate(
                                            "fecha_vencimiento"
                                    )
                                    .toLocalDate()
                    );

                    prestamo.setSaldoPendiente(
                            resultado.getDouble(
                                    "saldo_pendiente"
                            )
                    );

                    prestamo.setInteresPendiente(
                            resultado.getDouble(
                                    "interes_pendiente"
                            )
                    );

                    prestamo.setObservaciones(
                            resultado.getString(
                                    "observaciones"
                            )
                    );

                    prestamo.setEstado(
                            resultado.getString(
                                    "estado"
                            )
                    );

                    prestamo.setMotivoAnulacion(
                            resultado.getString("motivo_anulacion")
                    );

                    java.sql.Timestamp fechaAnulacion =
                            resultado.getTimestamp("fecha_anulacion");

                    if (fechaAnulacion != null) {
                        prestamo.setFechaAnulacion(
                                fechaAnulacion.toLocalDateTime()
                        );
                    }

                    int idUsuarioAnulacion =
                            resultado.getInt("id_usuario_anulacion");

                    if (!resultado.wasNull()) {
                        prestamo.setIdUsuarioAnulacion(
                                idUsuarioAnulacion
                        );
                    }

                    prestamo.setFechaRegistro(
                            resultado
                                    .getDate(
                                            "fecha_registro"
                                    )
                                    .toLocalDate()
                    );

                    return prestamo;
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al buscar el préstamo."
            );

            e.printStackTrace();
        }

        return null;
    }

    // =====================================================
    // LISTAR
    // =====================================================

    public List<Prestamo> listar() {

        List<Prestamo> listaPrestamos =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM prestamo
                ORDER BY id_prestamo
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(
                                sql
                        );

                ResultSet resultado =
                        sentencia.executeQuery()
        ) {

            while (resultado.next()) {

                Prestamo prestamo =
                        new Prestamo();

                prestamo.setIdPrestamo(
                        resultado.getInt(
                                "id_prestamo"
                        )
                );

                prestamo.setIdCliente(
                        resultado.getInt(
                                "id_cliente"
                        )
                );

                prestamo.setIdUsuario(
                        resultado.getInt(
                                "id_usuario"
                        )
                );

                prestamo.setIdGarantia(
                        resultado.getInt(
                                "id_garantia"
                        )
                );

                prestamo.setCodigoPrestamo(
                        resultado.getString(
                                "codigo_prestamo"
                        )
                );

                prestamo.setMontoPrestamo(
                        resultado.getDouble(
                                "monto_prestamo"
                        )
                );

                prestamo.setTasaInteres(
                        resultado.getDouble(
                                "tasa_interes"
                        )
                );

                prestamo.setPlazo(
                        resultado.getInt(
                                "plazo"
                        )
                );

                prestamo.setFechaPrestamo(
                        resultado
                                .getDate(
                                        "fecha_prestamo"
                                )
                                .toLocalDate()
                );

                prestamo.setFechaVencimiento(
                        resultado
                                .getDate(
                                        "fecha_vencimiento"
                                )
                                .toLocalDate()
                );

                prestamo.setSaldoPendiente(
                        resultado.getDouble(
                                "saldo_pendiente"
                        )
                );

                prestamo.setInteresPendiente(
                        resultado.getDouble(
                                "interes_pendiente"
                        )
                );

                prestamo.setObservaciones(
                        resultado.getString(
                                "observaciones"
                        )
                );

                prestamo.setEstado(
                        resultado.getString(
                                "estado"
                        )
                );

                prestamo.setMotivoAnulacion(
                        resultado.getString("motivo_anulacion")
                );

                java.sql.Timestamp fechaAnulacion =
                        resultado.getTimestamp("fecha_anulacion");

                if (fechaAnulacion != null) {
                    prestamo.setFechaAnulacion(
                            fechaAnulacion.toLocalDateTime()
                    );
                }

                int idUsuarioAnulacion =
                        resultado.getInt("id_usuario_anulacion");

                if (!resultado.wasNull()) {
                    prestamo.setIdUsuarioAnulacion(
                            idUsuarioAnulacion
                    );
                }

                prestamo.setFechaRegistro(
                        resultado
                                .getDate(
                                        "fecha_registro"
                                )
                                .toLocalDate()
                );

                listaPrestamos.add(
                        prestamo
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar los préstamos."
            );

            e.printStackTrace();
        }

        return listaPrestamos;
    }

    // =====================================================
    // ACTUALIZAR
    // =====================================================

    public boolean actualizar(
            Prestamo prestamo
    ) {

        String sql = """
                UPDATE prestamo
                SET
                    id_cliente = ?,
                    id_usuario = ?,
                    id_garantia = ?,
                    codigo_prestamo = ?,
                    monto_prestamo = ?,
                    tasa_interes = ?,
                    plazo = ?,
                    fecha_prestamo = ?,
                    fecha_vencimiento = ?,
                    saldo_pendiente = ?,
                    interes_pendiente = ?,
                    observaciones = ?,
                    estado = ?,
                    fecha_registro = ?
                WHERE id_prestamo = ?
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(
                                sql
                        )
        ) {

            sentencia.setInt(
                    1,
                    prestamo.getIdCliente()
            );

            sentencia.setInt(
                    2,
                    prestamo.getIdUsuario()
            );

            sentencia.setInt(
                    3,
                    prestamo.getIdGarantia()
            );

            sentencia.setString(
                    4,
                    prestamo.getCodigoPrestamo()
            );

            sentencia.setDouble(
                    5,
                    prestamo.getMontoPrestamo()
            );

            sentencia.setDouble(
                    6,
                    prestamo.getTasaInteres()
            );

            sentencia.setInt(
                    7,
                    prestamo.getPlazo()
            );

            sentencia.setDate(
                    8,
                    Date.valueOf(
                            prestamo.getFechaPrestamo()
                    )
            );

            sentencia.setDate(
                    9,
                    Date.valueOf(
                            prestamo.getFechaVencimiento()
                    )
            );

            sentencia.setDouble(
                    10,
                    prestamo.getSaldoPendiente()
            );

            sentencia.setDouble(
                    11,
                    prestamo.getInteresPendiente()
            );

            sentencia.setString(
                    12,
                    prestamo.getObservaciones()
            );

            sentencia.setString(
                    13,
                    prestamo.getEstado()
            );

            sentencia.setDate(
                    14,
                    Date.valueOf(
                            prestamo.getFechaRegistro()
                    )
            );

            sentencia.setInt(
                    15,
                    prestamo.getIdPrestamo()
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar el préstamo."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // VERIFICAR MOVIMIENTOS FINANCIEROS
    // =====================================================

    public boolean tienePagos(int idPrestamo) {
        String sql = "SELECT COUNT(*) AS total FROM pago WHERE id_prestamo = ?";
        try (PreparedStatement s = conexion.prepareStatement(sql)) {
            s.setInt(1, idPrestamo);
            try (ResultSet r = s.executeQuery()) {
                return r.next() && r.getInt("total") > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar pagos del préstamo.");
            e.printStackTrace();
            return true;
        }
    }

    public boolean tieneRenovaciones(int idPrestamo) {
        String sql = "SELECT COUNT(*) AS total FROM renovacion WHERE id_prestamo = ?";
        try (PreparedStatement s = conexion.prepareStatement(sql)) {
            s.setInt(1, idPrestamo);
            try (ResultSet r = s.executeQuery()) {
                return r.next() && r.getInt("total") > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar renovaciones del préstamo.");
            e.printStackTrace();
            return true;
        }
    }

    public boolean tieneMovimientosFinancieros(int idPrestamo) {
        return tienePagos(idPrestamo) || tieneRenovaciones(idPrestamo);
    }

    // =====================================================
    // VERIFICAR SI UNA GARANTÍA TIENE PRÉSTAMO PENDIENTE
    // =====================================================

    public boolean garantiaTienePrestamoPendiente(
            int idGarantia
    ) {

        String sql = """
                SELECT COUNT(*) AS total
                FROM prestamo
                WHERE id_garantia = ?
                  AND estado IN ('ACTIVO', 'VENCIDO')
                  AND saldo_pendiente > 0
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql)
        ) {

            sentencia.setInt(
                    1,
                    idGarantia
            );

            try (
                    ResultSet resultado =
                            sentencia.executeQuery()
            ) {

                if (resultado.next()) {

                    return resultado.getInt(
                            "total"
                    ) > 0;
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al verificar si la garantía "
                            + "tiene un préstamo pendiente."
            );

            e.printStackTrace();

            // Por seguridad bloqueamos el cambio
            // si ocurre un error de BD.
            return true;
        }

        return false;
    }

    // =====================================================
    // ANULAR PRÉSTAMO
    // =====================================================

    public boolean anular(
            int idPrestamo,
            String motivo,
            int idUsuarioAnulacion
    ) {

        String sql = """
                UPDATE prestamo
                SET estado = 'ANULADO',
                    motivo_anulacion = ?,
                    fecha_anulacion = NOW(),
                    id_usuario_anulacion = ?
                WHERE id_prestamo = ?
                  AND estado IN ('ACTIVO', 'VENCIDO')
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql)
        ) {

            sentencia.setString(
                    1,
                    motivo
            );

            sentencia.setInt(
                    2,
                    idUsuarioAnulacion
            );

            sentencia.setInt(
                    3,
                    idPrestamo
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al anular el préstamo."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // ELIMINAR
    // =====================================================

    public boolean eliminar(
            int idPrestamo
    ) {

        String sql = """
                DELETE FROM prestamo
                WHERE id_prestamo = ?
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(
                                sql
                        )
        ) {

            sentencia.setInt(
                    1,
                    idPrestamo
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al eliminar el préstamo."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // ACTUALIZAR ESTADOS SEGÚN FECHA DE VENCIMIENTO
    // =====================================================

    public void actualizarEstadosPorFecha() {

        String sqlVencidos = """
                UPDATE prestamo
                SET estado = 'VENCIDO'
                WHERE estado = 'ACTIVO'
                  AND fecha_vencimiento < CURDATE()
                  AND saldo_pendiente > 0
                """;

        String sqlActivos = """
                UPDATE prestamo
                SET estado = 'ACTIVO'
                WHERE estado = 'VENCIDO'
                  AND fecha_vencimiento >= CURDATE()
                  AND saldo_pendiente > 0
                """;

        try {

            PreparedStatement sentenciaVencidos =
                    conexion.prepareStatement(
                            sqlVencidos
                    );

            sentenciaVencidos.executeUpdate();

            sentenciaVencidos.close();

            PreparedStatement sentenciaActivos =
                    conexion.prepareStatement(
                            sqlActivos
                    );

            sentenciaActivos.executeUpdate();

            sentenciaActivos.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar los estados "
                            + "de los préstamos por fecha."
            );

            e.printStackTrace();
        }
    }

    // =====================================================
    // REMATAR / VENDER GARANTÍA (TRANSACCIÓN COMPLETA)
    // =====================================================

    public boolean rematarGarantia(
            int idPrestamo,
            int idGarantia,
            double montoVenta,
            String observacion,
            int idUsuario
    ) {
        String sqlPrestamo = """
                UPDATE prestamo
                SET estado = 'CANCELADO',
                    saldo_pendiente = 0,
                    interes_pendiente = 0,
                    observaciones = CONCAT(
                        COALESCE(observaciones, ''),
                        CASE WHEN COALESCE(observaciones, '') = '' THEN '' ELSE ' | ' END,
                        ?
                    )
                WHERE id_prestamo = ?
                  AND estado = 'VENCIDO'
                """;

        String sqlGarantia = """
                UPDATE garantia
                SET estado = 'VENDIDA'
                WHERE id_garantia = ?
                """;

        String sqlAuditoria = """
                INSERT INTO auditoria (id_usuario, accion, descripcion, fecha, hora)
                VALUES (?, 'REMATAR_GARANTIA', ?, CURDATE(), CURTIME())
                """;

        try {
            conexion.setAutoCommit(false);

            String nota = "Rematada/Vendida por Bs. " + montoVenta
                    + (observacion != null && !observacion.isBlank() ? " - " + observacion.trim() : "");

            try (PreparedStatement psPrestamo = conexion.prepareStatement(sqlPrestamo)) {
                psPrestamo.setString(1, nota);
                psPrestamo.setInt(2, idPrestamo);
                if (psPrestamo.executeUpdate() == 0) {
                    conexion.rollback();
                    return false;
                }
            }

            try (PreparedStatement psGarantia = conexion.prepareStatement(sqlGarantia)) {
                psGarantia.setInt(1, idGarantia);
                if (psGarantia.executeUpdate() == 0) {
                    conexion.rollback();
                    return false;
                }
            }

            try (PreparedStatement psAuditoria = conexion.prepareStatement(sqlAuditoria)) {
                psAuditoria.setInt(1, idUsuario);
                psAuditoria.setString(2, "Préstamo ID " + idPrestamo + " liquidado por remate de garantía ID "
                        + idGarantia + ". Monto venta: Bs. " + montoVenta
                        + (observacion != null && !observacion.isBlank() ? ". Obs: " + observacion.trim() : ""));
                psAuditoria.executeUpdate();
            }

            conexion.commit();
            return true;

        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            System.out.println("Error al rematar/vender la garantía.");
            e.printStackTrace();
            return false;
        } finally {
            try {
                conexion.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}