package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Garantia;

public class GarantiaDAO {

    private Connection conexion;

    public GarantiaDAO() {

        conexion =
                Conexion.getConexion();
    }

    // =====================================================
    // GENERAR SIGUIENTE CÓDIGO DE GARANTÍA
    // =====================================================

    public String generarSiguienteCodigo() {

        String sql = """
                SELECT COALESCE(
                    MAX(
                        CAST(
                            SUBSTRING(
                                codigo_garantia,
                                5
                            )
                            AS UNSIGNED
                        )
                    ),
                    0
                ) + 1 AS siguiente
                FROM garantia
                WHERE codigo_garantia LIKE 'GAR-%'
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
                        "GAR-%04d",
                        siguiente
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al generar "
                            + "el código de la garantía."
            );

            e.printStackTrace();
        }

        return null;
    }

    // =====================================================
    // INSERTAR
    // =====================================================

    public boolean insertar(
            Garantia garantia
    ) {

        String sql = """
                INSERT INTO garantia (
                    id_cliente,
                    codigo_garantia,
                    tipo,
                    descripcion,
                    marca,
                    modelo,
                    serie,
                    color,
                    valor_estimado,
                    observaciones,
                    estado,
                    fecha_registro
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    )
        ) {

            sentencia.setInt(
                    1,
                    garantia.getIdCliente()
            );

            sentencia.setString(
                    2,
                    garantia.getCodigoGarantia()
            );

            sentencia.setString(
                    3,
                    garantia.getTipo()
            );

            sentencia.setString(
                    4,
                    garantia.getDescripcion()
            );

            sentencia.setString(
                    5,
                    garantia.getMarca()
            );

            sentencia.setString(
                    6,
                    garantia.getModelo()
            );

            sentencia.setString(
                    7,
                    garantia.getSerie()
            );

            sentencia.setString(
                    8,
                    garantia.getColor()
            );

            sentencia.setDouble(
                    9,
                    garantia.getValorEstimado()
            );

            sentencia.setString(
                    10,
                    garantia.getObservaciones()
            );

            sentencia.setString(
                    11,
                    garantia.getEstado()
            );

            sentencia.setDate(
                    12,
                    java.sql.Date.valueOf(
                            garantia.getFechaRegistro()
                    )
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al insertar la garantía."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // BUSCAR POR ID
    // =====================================================

    public Garantia buscarPorId(
            int idGarantia
    ) {

        String sql = """
                SELECT *
                FROM garantia
                WHERE id_garantia = ?
                """;

        try (
            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    )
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

                    return construirGarantia(
                            resultado
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al buscar la garantía."
            );

            e.printStackTrace();
        }

        return null;
    }

    // =====================================================
    // LISTAR
    // ÚLTIMAS GARANTÍAS PRIMERO
    // =====================================================

    public List<Garantia> listar() {

        List<Garantia> listaGarantias =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM garantia
                ORDER BY id_garantia DESC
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

                listaGarantias.add(
                        construirGarantia(
                                resultado
                        )
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar las garantías."
            );

            e.printStackTrace();
        }

        return listaGarantias;
    }

    // =====================================================
    // LISTAR GARANTÍAS POR CLIENTE
    // =====================================================

    public List<Garantia> listarPorCliente(
            int idCliente
    ) {

        List<Garantia> listaGarantias =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM garantia
                WHERE id_cliente = ?
                ORDER BY id_garantia DESC
                """;

        try (
            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    )
        ) {

            sentencia.setInt(
                    1,
                    idCliente
            );

            try (
                ResultSet resultado =
                        sentencia.executeQuery()
            ) {

                while (resultado.next()) {

                    listaGarantias.add(
                            construirGarantia(
                                    resultado
                            )
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar las garantías "
                            + "del cliente."
            );

            e.printStackTrace();
        }

        return listaGarantias;
    }

    // =====================================================
    // LISTAR GARANTÍAS DISPONIBLES POR CLIENTE
    // =====================================================

    public List<Garantia> listarDisponiblesPorCliente(
            int idCliente
    ) {

        List<Garantia> listaGarantias =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM garantia
                WHERE id_cliente = ?
                  AND UPPER(estado) = 'DISPONIBLE'
                ORDER BY id_garantia DESC
                """;

        try (
            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    )
        ) {

            sentencia.setInt(
                    1,
                    idCliente
            );

            try (
                ResultSet resultado =
                        sentencia.executeQuery()
            ) {

                while (resultado.next()) {

                    listaGarantias.add(
                            construirGarantia(
                                    resultado
                            )
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar las garantías "
                            + "disponibles del cliente."
            );

            e.printStackTrace();
        }

        return listaGarantias;
    }

    // =====================================================
    // ACTUALIZAR
    // =====================================================

    public boolean actualizar(
            Garantia garantia
    ) {

        String sql = """
                UPDATE garantia
                SET id_cliente = ?,
                    codigo_garantia = ?,
                    tipo = ?,
                    descripcion = ?,
                    marca = ?,
                    modelo = ?,
                    serie = ?,
                    color = ?,
                    valor_estimado = ?,
                    observaciones = ?,
                    estado = ?,
                    fecha_registro = ?
                WHERE id_garantia = ?
                """;

        try (
            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    )
        ) {

            sentencia.setInt(
                    1,
                    garantia.getIdCliente()
            );

            sentencia.setString(
                    2,
                    garantia.getCodigoGarantia()
            );

            sentencia.setString(
                    3,
                    garantia.getTipo()
            );

            sentencia.setString(
                    4,
                    garantia.getDescripcion()
            );

            sentencia.setString(
                    5,
                    garantia.getMarca()
            );

            sentencia.setString(
                    6,
                    garantia.getModelo()
            );

            sentencia.setString(
                    7,
                    garantia.getSerie()
            );

            sentencia.setString(
                    8,
                    garantia.getColor()
            );

            sentencia.setDouble(
                    9,
                    garantia.getValorEstimado()
            );

            sentencia.setString(
                    10,
                    garantia.getObservaciones()
            );

            sentencia.setString(
                    11,
                    garantia.getEstado()
            );

            sentencia.setDate(
                    12,
                    java.sql.Date.valueOf(
                            garantia.getFechaRegistro()
                    )
            );

            sentencia.setInt(
                    13,
                    garantia.getIdGarantia()
            );

            int filasActualizadas =
                    sentencia.executeUpdate();

            return filasActualizadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar la garantía."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // ELIMINAR
    // =====================================================

    public boolean eliminar(
            int idGarantia
    ) {

        String sql = """
                DELETE FROM garantia
                WHERE id_garantia = ?
                """;

        try (
            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    )
        ) {

            sentencia.setInt(
                    1,
                    idGarantia
            );

            int filasEliminadas =
                    sentencia.executeUpdate();

            return filasEliminadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al eliminar la garantía."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // CONSTRUIR OBJETO GARANTÍA
    // =====================================================

    private Garantia construirGarantia(
            ResultSet resultado
    ) throws SQLException {

        Garantia garantia =
                new Garantia();

        garantia.setIdGarantia(
                resultado.getInt(
                        "id_garantia"
                )
        );

        garantia.setIdCliente(
                resultado.getInt(
                        "id_cliente"
                )
        );

        garantia.setCodigoGarantia(
                resultado.getString(
                        "codigo_garantia"
                )
        );

        garantia.setTipo(
                resultado.getString(
                        "tipo"
                )
        );

        garantia.setDescripcion(
                resultado.getString(
                        "descripcion"
                )
        );

        garantia.setMarca(
                resultado.getString(
                        "marca"
                )
        );

        garantia.setModelo(
                resultado.getString(
                        "modelo"
                )
        );

        garantia.setSerie(
                resultado.getString(
                        "serie"
                )
        );

        garantia.setColor(
                resultado.getString(
                        "color"
                )
        );

        garantia.setValorEstimado(
                resultado.getDouble(
                        "valor_estimado"
                )
        );

        garantia.setObservaciones(
                resultado.getString(
                        "observaciones"
                )
        );

        garantia.setEstado(
                resultado.getString(
                        "estado"
                )
        );

        java.sql.Date fecha =
                resultado.getDate(
                        "fecha_registro"
                );

        if (fecha != null) {

            garantia.setFechaRegistro(
                    fecha.toLocalDate()
            );
        }

        return garantia;
    }
}