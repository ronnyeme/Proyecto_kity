package bo.edu.kity.servicio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

import bo.edu.kity.conexion.Conexion;

public class RenovacionServicio {

    public boolean registrarRenovacion(
            int idPrestamo,
            int idUsuario,
            String observaciones
    ) {

        Connection conexion =
                Conexion.getConexion();

        if (conexion == null) {

            return false;
        }

        // =================================================
        // SQL
        // =================================================

        String sqlBuscarPrestamo = """
                SELECT
                    saldo_pendiente,
                    tasa_interes,
                    interes_pendiente,
                    fecha_vencimiento,
                    estado
                FROM prestamo
                WHERE id_prestamo = ?
                FOR UPDATE
                """;

        String sqlNumeroRenovacion = """
                SELECT
                    COALESCE(
                        MAX(numero_renovacion),
                        0
                    ) + 1 AS siguiente
                FROM renovacion
                WHERE id_prestamo = ?
                """;

        String sqlSiguienteCodigo = """
                SELECT
                    COALESCE(
                        MAX(id_renovacion),
                        0
                    ) + 1 AS siguiente
                FROM renovacion
                """;

        String sqlInsertarRenovacion = """
                INSERT INTO renovacion (
                    id_prestamo,
                    id_usuario,
                    codigo_renovacion,
                    numero_renovacion,
                    fecha_renovacion,
                    capital_base,
                    tasa_interes,
                    monto_interes,
                    meses_renovados,
                    fecha_vencimiento_anterior,
                    nueva_fecha_vencimiento,
                    observaciones,
                    fecha_registro
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        String sqlActualizarPrestamo = """
                UPDATE prestamo
                SET
                    fecha_vencimiento = ?,
                    interes_pendiente = ?,
                    estado = 'ACTIVO'
                WHERE id_prestamo = ?
                """;

        String sqlAuditoria = """
                INSERT INTO auditoria (
                    id_usuario,
                    accion,
                    descripcion,
                    fecha,
                    hora
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        try {

            conexion.setAutoCommit(
                    false
            );

            // =================================================
            // VARIABLES
            // =================================================

            double capitalBase;
            double tasaInteres;
            double interesPendienteActual;

            LocalDate vencimientoAnterior;

            String estado;

            // =================================================
            // 1. BUSCAR Y BLOQUEAR PRÉSTAMO
            // =================================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlBuscarPrestamo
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

                    if (!resultado.next()) {

                        conexion.rollback();

                        return false;
                    }

                    capitalBase =
                            resultado.getDouble(
                                    "saldo_pendiente"
                            );

                    tasaInteres =
                            resultado.getDouble(
                                    "tasa_interes"
                            );

                    interesPendienteActual =
                            resultado.getDouble(
                                    "interes_pendiente"
                            );

                    vencimientoAnterior =
                            resultado
                                    .getDate(
                                            "fecha_vencimiento"
                                    )
                                    .toLocalDate();

                    estado =
                            resultado.getString(
                                    "estado"
                            );
                }
            }

            // =================================================
            // 2. VALIDAR ESTADO
            // ACTIVO O VENCIDO PUEDEN RENOVARSE
            // =================================================

            boolean estadoPermitido =
                    "ACTIVO".equalsIgnoreCase(
                            estado
                    )
                    ||
                    "VENCIDO".equalsIgnoreCase(
                            estado
                    );

            if (!estadoPermitido) {

                conexion.rollback();

                return false;
            }

            // =================================================
            // 3. VALIDAR CAPITAL
            // =================================================

            if (capitalBase <= 0) {

                conexion.rollback();

                return false;
            }

            // =================================================
            // IMPORTANTE:
            //
            // Ya NO exigimos:
            //
            // interesPendienteActual > 0
            //
            // Porque el interés pudo haber sido pagado
            // previamente mediante FrmPago.
            // =================================================

            capitalBase =
                    redondear(
                            capitalBase
                    );

            interesPendienteActual =
                    redondear(
                            Math.max(
                                    0,
                                    interesPendienteActual
                            )
                    );

            tasaInteres =
                    redondear(
                            tasaInteres
                    );

            // =================================================
            // 4. INTERÉS PAGADO EN ESTA RENOVACIÓN
            //
            // Si todavía existía interés pendiente,
            // se considera pagado al renovar.
            //
            // Si ya fue pagado anteriormente:
            // interesPagado = 0
            // =================================================

            double interesPagado =
                    interesPendienteActual;

            // =================================================
            // 5. GENERAR NUEVO INTERÉS
            // =================================================

            double nuevoInteresPendiente =
                    capitalBase
                            * tasaInteres
                            / 100.0;

            nuevoInteresPendiente =
                    redondear(
                            nuevoInteresPendiente
                    );

            // =================================================
            // 6. NUEVA FECHA
            // =================================================

            int mesesRenovados =
                    1;

            LocalDate nuevaFechaVencimiento =
                    vencimientoAnterior
                            .plusMonths(
                                    mesesRenovados
                            );

            // =================================================
            // 7. NÚMERO DE RENOVACIÓN
            // =================================================

            int numeroRenovacion;

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlNumeroRenovacion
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

                    resultado.next();

                    numeroRenovacion =
                            resultado.getInt(
                                    "siguiente"
                            );
                }
            }

            // =================================================
            // 8. CÓDIGO AUTOMÁTICO
            // =================================================

            int siguienteCodigo;

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlSiguienteCodigo
                            );

                    ResultSet resultado =
                            sentencia.executeQuery()
            ) {

                resultado.next();

                siguienteCodigo =
                        resultado.getInt(
                                "siguiente"
                        );
            }

            String codigoRenovacion =
                    String.format(
                            "REN-%04d",
                            siguienteCodigo
                    );

            LocalDate fechaActual =
                    LocalDate.now();

            // =================================================
            // 9. INSERTAR RENOVACIÓN
            // =================================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlInsertarRenovacion
                            )
            ) {

                sentencia.setInt(
                        1,
                        idPrestamo
                );

                sentencia.setInt(
                        2,
                        idUsuario
                );

                sentencia.setString(
                        3,
                        codigoRenovacion
                );

                sentencia.setInt(
                        4,
                        numeroRenovacion
                );

                sentencia.setDate(
                        5,
                        java.sql.Date.valueOf(
                                fechaActual
                        )
                );

                sentencia.setDouble(
                        6,
                        capitalBase
                );

                sentencia.setDouble(
                        7,
                        tasaInteres
                );

                /*
                 * Puede ser 0 si el interés anterior
                 * ya fue pagado mediante un recibo.
                 */
                sentencia.setDouble(
                        8,
                        interesPagado
                );

                sentencia.setInt(
                        9,
                        mesesRenovados
                );

                sentencia.setDate(
                        10,
                        java.sql.Date.valueOf(
                                vencimientoAnterior
                        )
                );

                sentencia.setDate(
                        11,
                        java.sql.Date.valueOf(
                                nuevaFechaVencimiento
                        )
                );

                sentencia.setString(
                        12,
                        observaciones
                );

                sentencia.setDate(
                        13,
                        java.sql.Date.valueOf(
                                fechaActual
                        )
                );

                int filas =
                        sentencia.executeUpdate();

                if (filas != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // =================================================
            // 10. ACTUALIZAR PRÉSTAMO
            // =================================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlActualizarPrestamo
                            )
            ) {

                sentencia.setDate(
                        1,
                        java.sql.Date.valueOf(
                                nuevaFechaVencimiento
                        )
                );

                sentencia.setDouble(
                        2,
                        nuevoInteresPendiente
                );

                sentencia.setInt(
                        3,
                        idPrestamo
                );

                int filas =
                        sentencia.executeUpdate();

                if (filas != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // =================================================
            // 11. AUDITORÍA
            // =================================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlAuditoria
                            )
            ) {

                sentencia.setInt(
                        1,
                        idUsuario
                );

                sentencia.setString(
                        2,
                        "RENOVAR_PRESTAMO"
                );

                sentencia.setString(
                        3,
                        "Renovó el préstamo ID "
                                + idPrestamo
                                + ". Interés pendiente anterior pagado: Bs. "
                                + interesPagado
                                + ". Capital pendiente: Bs. "
                                + capitalBase
                                + ". Nuevo interés pendiente: Bs. "
                                + nuevoInteresPendiente
                                + ". Vencimiento anterior: "
                                + vencimientoAnterior
                                + ". Nuevo vencimiento: "
                                + nuevaFechaVencimiento
                );

                sentencia.setDate(
                        4,
                        java.sql.Date.valueOf(
                                fechaActual
                        )
                );

                sentencia.setTime(
                        5,
                        java.sql.Time.valueOf(
                                LocalTime.now()
                                        .withNano(0)
                        )
                );

                int filas =
                        sentencia.executeUpdate();

                if (filas != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // =================================================
            // 12. CONFIRMAR TRANSACCIÓN
            // =================================================

            conexion.commit();

            return true;

        } catch (SQLException e) {

            try {

                conexion.rollback();

            } catch (SQLException ex) {

                ex.printStackTrace();
            }

            System.out.println(
                    "Error al registrar la renovación."
            );

            e.printStackTrace();

            return false;

        } finally {

            try {

                conexion.setAutoCommit(
                        true
                );

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }

    // =====================================================
    // REDONDEAR
    // =====================================================

    private double redondear(
            double valor
    ) {

        return Math.round(
                valor * 100.0
        ) / 100.0;
    }
}