package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Pago;

public class PagoDAO {

    private Connection conexion;

    public PagoDAO() {

        conexion =
                Conexion.getConexion();
    }


    // Método para insertar un pago
    public boolean insertar(Pago pago) {

   String sql = """
        INSERT INTO pago (
            id_prestamo,
            numero_recibo,
            fecha_pago,
            monto_pago,
            monto_interes,
            monto_capital,
            saldo_restante,
            tipo_pago,
            observaciones,
            fecha_registro
        )
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(sql);

         sentencia.setInt(
        1,
        pago.getIdPrestamo()
);

sentencia.setString(
        2,
        pago.getNumeroRecibo()
);

sentencia.setDate(
        3,
        java.sql.Date.valueOf(
                pago.getFechaPago()
        )
);

sentencia.setDouble(
        4,
        pago.getMontoPago()
);

sentencia.setDouble(
        5,
        pago.getMontoInteres()
);

sentencia.setDouble(
        6,
        pago.getMontoCapital()
);

sentencia.setDouble(
        7,
        pago.getSaldoRestante()
);

sentencia.setString(
        8,
        pago.getTipoPago()
);

sentencia.setString(
        9,
        pago.getObservaciones()
);

sentencia.setDate(
        10,
        java.sql.Date.valueOf(
                pago.getFechaRegistro()
        )
);
            int filasAfectadas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al insertar el pago."
            );

            e.printStackTrace();

            return false;
        }
    }
    // Método para buscar un pago por su ID
public Pago buscarPorId(int idPago) {

    String sql = """
            SELECT *
            FROM pago
            WHERE id_pago = ?
            """;

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(sql);

        sentencia.setInt(
                1,
                idPago
        );

        ResultSet resultado =
                sentencia.executeQuery();

        if (resultado.next()) {

            Pago pago =
                    new Pago();

            pago.setIdPago(
                    resultado.getInt(
                            "id_pago"
                    )
            );

            pago.setIdPrestamo(
                    resultado.getInt(
                            "id_prestamo"
                    )
            );

            pago.setNumeroRecibo(
                    resultado.getString(
                            "numero_recibo"
                    )
            );

            pago.setFechaPago(
                    resultado.getDate(
                            "fecha_pago"
                    ).toLocalDate()
            );

            pago.setMontoPago(
                    resultado.getDouble(
                            "monto_pago"
                    )
            );
            pago.setMontoInteres(
        resultado.getDouble(
                "monto_interes"
        )
);

pago.setMontoCapital(
        resultado.getDouble(
                "monto_capital"
        )
);

            pago.setSaldoRestante(
                    resultado.getDouble(
                            "saldo_restante"
                    )
            );

            pago.setTipoPago(
                    resultado.getString(
                            "tipo_pago"
                    )
            );

            pago.setObservaciones(
                    resultado.getString(
                            "observaciones"
                    )
            );

            pago.setFechaRegistro(
                    resultado.getDate(
                            "fecha_registro"
                    ).toLocalDate()
            );

            resultado.close();
            sentencia.close();

            return pago;
        }

        resultado.close();
        sentencia.close();

        return null;

    } catch (SQLException e) {

        System.out.println(
                "Error al buscar el pago."
        );

        e.printStackTrace();

        return null;
    }
}
// Método para listar todos los pagos
public List<Pago> listar() {

    List<Pago> listaPagos =
            new ArrayList<>();

    String sql = """
            SELECT *
            FROM pago
            ORDER BY id_pago
            """;

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(sql);

        ResultSet resultado =
                sentencia.executeQuery();

        while (resultado.next()) {

            Pago pago =
                    new Pago();

            pago.setIdPago(
                    resultado.getInt(
                            "id_pago"
                    )
            );

            pago.setIdPrestamo(
                    resultado.getInt(
                            "id_prestamo"
                    )
            );

            pago.setNumeroRecibo(
                    resultado.getString(
                            "numero_recibo"
                    )
            );

            pago.setFechaPago(
                    resultado.getDate(
                            "fecha_pago"
                    ).toLocalDate()
            );

            pago.setMontoPago(
                    resultado.getDouble(
                            "monto_pago"
                    )
            );
pago.setMontoInteres(
        resultado.getDouble(
                "monto_interes"
        )
);

pago.setMontoCapital(
        resultado.getDouble(
                "monto_capital"
        )
);
            pago.setSaldoRestante(
                    resultado.getDouble(
                            "saldo_restante"
                    )
            );

            pago.setTipoPago(
                    resultado.getString(
                            "tipo_pago"
                    )
            );

            pago.setObservaciones(
                    resultado.getString(
                            "observaciones"
                    )
            );

            pago.setFechaRegistro(
                    resultado.getDate(
                            "fecha_registro"
                    ).toLocalDate()
            );

            listaPagos.add(
                    pago
            );
        }

        resultado.close();
        sentencia.close();

    } catch (SQLException e) {

        System.out.println(
                "Error al listar los pagos."
        );

        e.printStackTrace();
    }

    return listaPagos;
}
// Método para actualizar un pago
public boolean actualizar(Pago pago) {

   String sql = """
        UPDATE pago
        SET id_prestamo = ?,
            numero_recibo = ?,
            fecha_pago = ?,
            monto_pago = ?,
            monto_interes = ?,
            monto_capital = ?,
            saldo_restante = ?,
            tipo_pago = ?,
            observaciones = ?,
            fecha_registro = ?
        WHERE id_pago = ?
        """;

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(sql);

       sentencia.setInt(
        1,
        pago.getIdPrestamo()
);

sentencia.setString(
        2,
        pago.getNumeroRecibo()
);

sentencia.setDate(
        3,
        java.sql.Date.valueOf(
                pago.getFechaPago()
        )
);

sentencia.setDouble(
        4,
        pago.getMontoPago()
);

sentencia.setDouble(
        5,
        pago.getMontoInteres()
);

sentencia.setDouble(
        6,
        pago.getMontoCapital()
);

sentencia.setDouble(
        7,
        pago.getSaldoRestante()
);

sentencia.setString(
        8,
        pago.getTipoPago()
);

sentencia.setString(
        9,
        pago.getObservaciones()
);

sentencia.setDate(
        10,
        java.sql.Date.valueOf(
                pago.getFechaRegistro()
        )
);

sentencia.setInt(
        11,
        pago.getIdPago()
);

        int filasActualizadas =
                sentencia.executeUpdate();

        sentencia.close();

        return filasActualizadas > 0;

    } catch (SQLException e) {

        System.out.println(
                "Error al actualizar el pago."
        );

        e.printStackTrace();

        return false;
    }
}
// Método para eliminar un pago
public boolean eliminar(int idPago) {

    String sql = """
            DELETE FROM pago
            WHERE id_pago = ?
            """;

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(sql);

        sentencia.setInt(
                1,
                idPago
        );

        int filasEliminadas =
                sentencia.executeUpdate();

        sentencia.close();

        return filasEliminadas > 0;

    } catch (SQLException e) {

        System.out.println(
                "Error al eliminar el pago."
        );

        e.printStackTrace();

        return false;
    }
}
// Método para generar el siguiente número de recibo
public String generarSiguienteNumeroRecibo() {

    String sql = """
            SELECT COALESCE(
                MAX(id_pago),
                0
            ) + 1 AS siguiente
            FROM pago
            """;

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(
                        sql
                );

        ResultSet resultado =
                sentencia.executeQuery();

        int siguiente = 1;

        if (resultado.next()) {

            siguiente =
                    resultado.getInt(
                            "siguiente"
                    );
        }

        resultado.close();
        sentencia.close();

        return String.format(
                "REC-%04d",
                siguiente
        );

    } catch (SQLException e) {

        System.out.println(
                "Error al generar "
                        + "el número de recibo."
        );

        e.printStackTrace();

        return null;
    }
}
// =====================================================
// LISTAR PAGOS POR PRÉSTAMO
// =====================================================

public List<Pago> listarPorPrestamo(
        int idPrestamo
) {

    List<Pago> lista =
            new ArrayList<>();

    String sql = """
            SELECT *
            FROM pago
            WHERE id_prestamo = ?
            ORDER BY id_pago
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

            while (
                    resultado.next()
            ) {

                Pago pago =
                        new Pago();

                pago.setIdPago(
                        resultado.getInt(
                                "id_pago"
                        )
                );

                pago.setIdPrestamo(
                        resultado.getInt(
                                "id_prestamo"
                        )
                );

                pago.setNumeroRecibo(
                        resultado.getString(
                                "numero_recibo"
                        )
                );

                pago.setFechaPago(
                        resultado.getDate(
                                "fecha_pago"
                        ).toLocalDate()
                );

                pago.setMontoPago(
                        resultado.getDouble(
                                "monto_pago"
                        )
                );

                pago.setMontoInteres(
                        resultado.getDouble(
                                "monto_interes"
                        )
                );

                pago.setMontoCapital(
                        resultado.getDouble(
                                "monto_capital"
                        )
                );

                pago.setSaldoRestante(
                        resultado.getDouble(
                                "saldo_restante"
                        )
                );

                pago.setTipoPago(
                        resultado.getString(
                                "tipo_pago"
                        )
                );

                pago.setObservaciones(
                        resultado.getString(
                                "observaciones"
                        )
                );

                pago.setFechaRegistro(
                        resultado.getDate(
                                "fecha_registro"
                        ).toLocalDate()
                );

                lista.add(
                        pago
                );
            }
        }

    } catch (
            SQLException e
    ) {

        System.out.println(
                "Error al listar los pagos del préstamo."
        );

        e.printStackTrace();
    }

    return lista;
}
}