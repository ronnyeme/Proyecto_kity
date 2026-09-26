package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Renovacion;

public class RenovacionDAO {

    private final Connection conexion;

    public RenovacionDAO() {

        conexion =
                Conexion.getConexion();
    }

    public boolean insertar(
            Renovacion renovacion
    ) {

        String sql = """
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

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            sentencia.setInt(
                    1,
                    renovacion.getIdPrestamo()
            );

            sentencia.setInt(
                    2,
                    renovacion.getIdUsuario()
            );

            sentencia.setString(
                    3,
                    renovacion.getCodigoRenovacion()
            );

            sentencia.setInt(
                    4,
                    renovacion.getNumeroRenovacion()
            );

            sentencia.setDate(
                    5,
                    java.sql.Date.valueOf(
                            renovacion.getFechaRenovacion()
                    )
            );

            sentencia.setDouble(
                    6,
                    renovacion.getCapitalBase()
            );

            sentencia.setDouble(
                    7,
                    renovacion.getTasaInteres()
            );

            sentencia.setDouble(
                    8,
                    renovacion.getMontoInteres()
            );

            sentencia.setInt(
                    9,
                    renovacion.getMesesRenovados()
            );

            sentencia.setDate(
                    10,
                    java.sql.Date.valueOf(
                            renovacion
                                    .getFechaVencimientoAnterior()
                    )
            );

            sentencia.setDate(
                    11,
                    java.sql.Date.valueOf(
                            renovacion
                                    .getNuevaFechaVencimiento()
                    )
            );

            sentencia.setString(
                    12,
                    renovacion.getObservaciones()
            );

            sentencia.setDate(
                    13,
                    java.sql.Date.valueOf(
                            renovacion.getFechaRegistro()
                    )
            );

            int filas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al insertar la renovación."
            );

            e.printStackTrace();

            return false;
        }
    }

    public List<Renovacion> listarPorPrestamo(
            int idPrestamo
    ) {

        List<Renovacion> lista =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM renovacion
                WHERE id_prestamo = ?
                ORDER BY numero_renovacion
                """;

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            sentencia.setInt(
                    1,
                    idPrestamo
            );

            ResultSet resultado =
                    sentencia.executeQuery();

            while (resultado.next()) {

                Renovacion renovacion =
                        new Renovacion();

                renovacion.setIdRenovacion(
                        resultado.getInt(
                                "id_renovacion"
                        )
                );

                renovacion.setIdPrestamo(
                        resultado.getInt(
                                "id_prestamo"
                        )
                );

                renovacion.setIdUsuario(
                        resultado.getInt(
                                "id_usuario"
                        )
                );

                renovacion.setCodigoRenovacion(
                        resultado.getString(
                                "codigo_renovacion"
                        )
                );

                renovacion.setNumeroRenovacion(
                        resultado.getInt(
                                "numero_renovacion"
                        )
                );

                renovacion.setFechaRenovacion(
                        resultado.getDate(
                                "fecha_renovacion"
                        ).toLocalDate()
                );

                renovacion.setCapitalBase(
                        resultado.getDouble(
                                "capital_base"
                        )
                );

                renovacion.setTasaInteres(
                        resultado.getDouble(
                                "tasa_interes"
                        )
                );

                renovacion.setMontoInteres(
                        resultado.getDouble(
                                "monto_interes"
                        )
                );

                renovacion.setMesesRenovados(
                        resultado.getInt(
                                "meses_renovados"
                        )
                );

                renovacion
                        .setFechaVencimientoAnterior(
                                resultado.getDate(
                                        "fecha_vencimiento_anterior"
                                ).toLocalDate()
                        );

                renovacion
                        .setNuevaFechaVencimiento(
                                resultado.getDate(
                                        "nueva_fecha_vencimiento"
                                ).toLocalDate()
                        );

                renovacion.setObservaciones(
                        resultado.getString(
                                "observaciones"
                        )
                );

                renovacion.setFechaRegistro(
                        resultado.getDate(
                                "fecha_registro"
                        ).toLocalDate()
                );

                lista.add(
                        renovacion
                );
            }

            resultado.close();
            sentencia.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar las renovaciones."
            );

            e.printStackTrace();
        }

        return lista;
    }
}