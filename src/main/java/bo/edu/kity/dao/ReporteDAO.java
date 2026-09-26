package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;

public class ReporteDAO {

    private final Connection conexion;

    public ReporteDAO() {

        conexion =
                Conexion.getConexion();
    }

    // =====================================================
    // PRÉSTAMOS POR ESTADO
    // =====================================================

    public List<Object[]> listarPrestamosPorEstado(
            String estado
    ) {

        List<Object[]> lista =
                new ArrayList<>();

        String sql =
                """
                SELECT
                    p.codigo_prestamo,
                    CONCAT(
                        c.nombres,
                        ' ',
                        c.apellido_paterno,
                        ' ',
                        COALESCE(c.apellido_materno, '')
                    ) AS cliente,
                    c.ci,
                    p.monto_prestamo,
                    p.tasa_interes,
                    p.saldo_pendiente,
                    p.interes_pendiente,
                    p.fecha_prestamo,
                    p.fecha_vencimiento,
                    p.estado
                FROM prestamo p
                INNER JOIN cliente c
                    ON c.id_cliente = p.id_cliente
                WHERE p.estado = ?
                ORDER BY p.id_prestamo DESC
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql)
        ) {

            sentencia.setString(
                    1,
                    estado
            );

            try (
                    ResultSet resultado =
                            sentencia.executeQuery()
            ) {

                while (
                        resultado.next()
                ) {

                    lista.add(
                            new Object[]{
                                    resultado.getString(
                                            "codigo_prestamo"
                                    ),

                                    resultado.getString(
                                            "cliente"
                                    ),

                                    resultado.getString(
                                            "ci"
                                    ),

                                    resultado.getDouble(
                                            "monto_prestamo"
                                    ),

                                    resultado.getDouble(
                                            "tasa_interes"
                                    ),

                                    resultado.getDouble(
                                            "saldo_pendiente"
                                    ),

                                    resultado.getDouble(
                                            "interes_pendiente"
                                    ),

                                    resultado.getDate(
                                            "fecha_prestamo"
                                    ),

                                    resultado.getDate(
                                            "fecha_vencimiento"
                                    ),

                                    resultado.getString(
                                            "estado"
                                    )
                            }
                    );
                }
            }

        } catch (
                SQLException e
        ) {

            System.out.println(
                    "Error al generar reporte "
                            + "de préstamos por estado."
            );

            e.printStackTrace();
        }

        return lista;
    }

    // =====================================================
    // PAGOS POR RANGO DE FECHAS
    // =====================================================

    public List<Object[]> listarPagosPorRango(
            LocalDate fechaInicio,
            LocalDate fechaFin
    ) {

        List<Object[]> lista =
                new ArrayList<>();

        String sql =
                """
                SELECT
                    pg.numero_recibo,
                    pg.fecha_pago,
                    p.codigo_prestamo,
                    CONCAT(
                        c.nombres,
                        ' ',
                        c.apellido_paterno,
                        ' ',
                        COALESCE(c.apellido_materno, '')
                    ) AS cliente,
                    pg.monto_pago,
                    pg.monto_interes,
                    pg.monto_capital,
                    pg.saldo_restante,
                    pg.tipo_pago
                FROM pago pg
                INNER JOIN prestamo p
                    ON p.id_prestamo = pg.id_prestamo
                INNER JOIN cliente c
                    ON c.id_cliente = p.id_cliente
                WHERE pg.fecha_pago
                    BETWEEN ? AND ?
                ORDER BY pg.fecha_pago DESC,
                         pg.id_pago DESC
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql)
        ) {

            sentencia.setDate(
                    1,
                    java.sql.Date.valueOf(
                            fechaInicio
                    )
            );

            sentencia.setDate(
                    2,
                    java.sql.Date.valueOf(
                            fechaFin
                    )
            );

            try (
                    ResultSet resultado =
                            sentencia.executeQuery()
            ) {

                while (
                        resultado.next()
                ) {

                    lista.add(
                            new Object[]{
                                    resultado.getString(
                                            "numero_recibo"
                                    ),

                                    resultado.getDate(
                                            "fecha_pago"
                                    ),

                                    resultado.getString(
                                            "codigo_prestamo"
                                    ),

                                    resultado.getString(
                                            "cliente"
                                    ),

                                    resultado.getDouble(
                                            "monto_pago"
                                    ),

                                    resultado.getDouble(
                                            "monto_interes"
                                    ),

                                    resultado.getDouble(
                                            "monto_capital"
                                    ),

                                    resultado.getDouble(
                                            "saldo_restante"
                                    ),

                                    resultado.getString(
                                            "tipo_pago"
                                    )
                            }
                    );
                }
            }

        } catch (
                SQLException e
        ) {

            System.out.println(
                    "Error al generar reporte "
                            + "de pagos por fechas."
            );

            e.printStackTrace();
        }

        return lista;
    }

    // =====================================================
    // HISTORIAL DE PRÉSTAMOS POR CLIENTE
    // =====================================================

    public List<Object[]> listarPrestamosPorCliente(
            int idCliente
    ) {

        List<Object[]> lista =
                new ArrayList<>();

        String sql =
                """
                SELECT
                    p.codigo_prestamo,
                    p.monto_prestamo,
                    p.tasa_interes,
                    p.plazo,
                    p.fecha_prestamo,
                    p.fecha_vencimiento,
                    p.saldo_pendiente,
                    p.interes_pendiente,
                    p.estado,
                    g.codigo_garantia
                FROM prestamo p
                INNER JOIN garantia g
                    ON g.id_garantia = p.id_garantia
                WHERE p.id_cliente = ?
                ORDER BY p.id_prestamo DESC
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

                while (
                        resultado.next()
                ) {

                    lista.add(
                            new Object[]{
                                    resultado.getString(
                                            "codigo_prestamo"
                                    ),

                                    resultado.getDouble(
                                            "monto_prestamo"
                                    ),

                                    resultado.getDouble(
                                            "tasa_interes"
                                    ),

                                    resultado.getInt(
                                            "plazo"
                                    ),

                                    resultado.getDate(
                                            "fecha_prestamo"
                                    ),

                                    resultado.getDate(
                                            "fecha_vencimiento"
                                    ),

                                    resultado.getDouble(
                                            "saldo_pendiente"
                                    ),

                                    resultado.getDouble(
                                            "interes_pendiente"
                                    ),

                                    resultado.getString(
                                            "estado"
                                    ),

                                    resultado.getString(
                                            "codigo_garantia"
                                    )
                            }
                    );
                }
            }

        } catch (
                SQLException e
        ) {

            System.out.println(
                    "Error al generar historial "
                            + "de préstamos del cliente."
            );

            e.printStackTrace();
        }

        return lista;
    }

    // =====================================================
    // GARANTÍAS POR ESTADO
    // =====================================================

    public List<Object[]> listarGarantiasPorEstado(
            String estado
    ) {

        List<Object[]> lista =
                new ArrayList<>();

        String sql =
                """
                SELECT
                    codigo_garantia,
                    tipo,
                    descripcion,
                    marca,
                    modelo,
                    serie,
                    color,
                    valor_estimado,
                    estado,
                    fecha_registro
                FROM garantia
                WHERE estado = ?
                ORDER BY id_garantia DESC
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql)
        ) {

            sentencia.setString(
                    1,
                    estado
            );

            try (
                    ResultSet resultado =
                            sentencia.executeQuery()
            ) {

                while (
                        resultado.next()
                ) {

                    lista.add(
                            new Object[]{
                                    resultado.getString(
                                            "codigo_garantia"
                                    ),

                                    resultado.getString(
                                            "tipo"
                                    ),

                                    resultado.getString(
                                            "descripcion"
                                    ),

                                    resultado.getString(
                                            "marca"
                                    ),

                                    resultado.getString(
                                            "modelo"
                                    ),

                                    resultado.getString(
                                            "serie"
                                    ),

                                    resultado.getString(
                                            "color"
                                    ),

                                    resultado.getDouble(
                                            "valor_estimado"
                                    ),

                                    resultado.getString(
                                            "estado"
                                    ),

                                    resultado.getDate(
                                            "fecha_registro"
                                    )
                            }
                    );
                }
            }

        } catch (
                SQLException e
        ) {

            System.out.println(
                    "Error al generar reporte "
                            + "de garantías."
            );

            e.printStackTrace();
        }

        return lista;
    }

    // =====================================================
    // RESUMEN FINANCIERO
    // =====================================================

    public List<Object[]> obtenerResumenFinanciero() {

        List<Object[]> lista =
                new ArrayList<>();

        String sql =
                """
                SELECT
                    (SELECT COUNT(*)
                     FROM prestamo) AS total_prestamos,

                    (SELECT COUNT(*)
                     FROM prestamo
                     WHERE estado = 'ACTIVO')
                     AS prestamos_activos,

                    (SELECT COUNT(*)
                     FROM prestamo
                     WHERE estado = 'VENCIDO')
                     AS prestamos_vencidos,

                    (SELECT COUNT(*)
                     FROM prestamo
                     WHERE estado = 'CANCELADO')
                     AS prestamos_cancelados,

                    (SELECT COALESCE(
                        SUM(monto_prestamo), 0
                     )
                     FROM prestamo)
                     AS capital_prestado,

                    (SELECT COALESCE(
                        SUM(saldo_pendiente), 0
                     )
                     FROM prestamo
                     WHERE estado IN (
                        'ACTIVO',
                        'VENCIDO'
                     ))
                     AS capital_pendiente,

                    (SELECT COALESCE(
                        SUM(interes_pendiente), 0
                     )
                     FROM prestamo
                     WHERE estado IN (
                        'ACTIVO',
                        'VENCIDO'
                     ))
                     AS interes_pendiente,

                    (SELECT COALESCE(
                        SUM(monto_pago), 0
                     )
                     FROM pago)
                     AS total_cobrado,

                    (SELECT COALESCE(
                        SUM(monto_interes), 0
                     )
                     FROM pago)
                     AS intereses_cobrados,

                    (SELECT COALESCE(
                        SUM(monto_capital), 0
                     )
                     FROM pago)
                     AS capital_recuperado
                """;

        try (
                PreparedStatement sentencia =
                        conexion.prepareStatement(sql);

                ResultSet resultado =
                        sentencia.executeQuery()
        ) {

            if (
                    resultado.next()
            ) {

                lista.add(
                        new Object[]{
                                resultado.getInt(
                                        "total_prestamos"
                                ),

                                resultado.getInt(
                                        "prestamos_activos"
                                ),

                                resultado.getInt(
                                        "prestamos_vencidos"
                                ),

                                resultado.getInt(
                                        "prestamos_cancelados"
                                ),

                                resultado.getDouble(
                                        "capital_prestado"
                                ),

                                resultado.getDouble(
                                        "capital_pendiente"
                                ),

                                resultado.getDouble(
                                        "interes_pendiente"
                                ),

                                resultado.getDouble(
                                        "total_cobrado"
                                ),

                                resultado.getDouble(
                                        "intereses_cobrados"
                                ),

                                resultado.getDouble(
                                        "capital_recuperado"
                                )
                        }
                );
            }

        } catch (
                SQLException e
        ) {

            System.out.println(
                    "Error al obtener "
                            + "el resumen financiero."
            );

            e.printStackTrace();
        }

        return lista;
    }
}