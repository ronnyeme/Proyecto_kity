package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Auditoria;

public class AuditoriaDAO {

    // Atributo para la conexión
    private Connection conexion;

    // Constructor
    public AuditoriaDAO() {

        conexion =
                Conexion.getConexion();
    }

    // Método para insertar una auditoría
    public boolean insertar(
            Auditoria auditoria
    ) {

        String sql = """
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

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            sentencia.setInt(
                    1,
                    auditoria.getIdUsuario()
            );

            sentencia.setString(
                    2,
                    auditoria.getAccion()
            );

            sentencia.setString(
                    3,
                    auditoria.getDescripcion()
            );

            sentencia.setDate(
                    4,
                    java.sql.Date.valueOf(
                            auditoria.getFecha()
                    )
            );

            sentencia.setTime(
                    5,
                    java.sql.Time.valueOf(
                            auditoria.getHora()
                    )
            );

            int filasInsertadas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filasInsertadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al registrar la auditoría."
            );

            e.printStackTrace();

            return false;
        }
    }
    // Método para buscar una auditoría por su ID
public Auditoria buscarPorId(
        int idAuditoria
) {

    String sql = """
            SELECT *
            FROM auditoria
            WHERE id_auditoria = ?
            """;

    Auditoria auditoria = null;

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(
                        sql
                );

        sentencia.setInt(
                1,
                idAuditoria
        );

        java.sql.ResultSet resultado =
                sentencia.executeQuery();

        if (resultado.next()) {

            auditoria =
                    new Auditoria();

            auditoria.setIdAuditoria(
                    resultado.getInt(
                            "id_auditoria"
                    )
            );

            auditoria.setIdUsuario(
                    resultado.getInt(
                            "id_usuario"
                    )
            );

            auditoria.setAccion(
                    resultado.getString(
                            "accion"
                    )
            );

            auditoria.setDescripcion(
                    resultado.getString(
                            "descripcion"
                    )
            );

            auditoria.setFecha(
                    resultado.getDate(
                            "fecha"
                    ).toLocalDate()
            );

            auditoria.setHora(
                    resultado.getTime(
                            "hora"
                    ).toLocalTime()
            );
        }

        resultado.close();

        sentencia.close();

    } catch (SQLException e) {

        System.out.println(
                "Error al buscar la auditoría."
        );

        e.printStackTrace();
    }

    return auditoria;
}
// Método para listar todas las auditorías
public List<Auditoria> listar() {

    String sql = """
            SELECT *
            FROM auditoria
            ORDER BY id_auditoria
            """;

    List<Auditoria> listaAuditorias =
            new ArrayList<>();

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(
                        sql
                );

        ResultSet resultado =
                sentencia.executeQuery();

        while (resultado.next()) {

            Auditoria auditoria =
                    new Auditoria();

            auditoria.setIdAuditoria(
                    resultado.getInt(
                            "id_auditoria"
                    )
            );

            auditoria.setIdUsuario(
                    resultado.getInt(
                            "id_usuario"
                    )
            );

            auditoria.setAccion(
                    resultado.getString(
                            "accion"
                    )
            );

            auditoria.setDescripcion(
                    resultado.getString(
                            "descripcion"
                    )
            );

            auditoria.setFecha(
                    resultado.getDate(
                            "fecha"
                    ).toLocalDate()
            );

            auditoria.setHora(
                    resultado.getTime(
                            "hora"
                    ).toLocalTime()
            );

            listaAuditorias.add(
                    auditoria
            );
        }

        resultado.close();

        sentencia.close();

    } catch (SQLException e) {

        System.out.println(
                "Error al listar las auditorías."
        );

        e.printStackTrace();
    }

    return listaAuditorias;
}
// Método para actualizar una auditoría
public boolean actualizar(
        Auditoria auditoria
) {

    String sql = """
            UPDATE auditoria
            SET id_usuario = ?,
                accion = ?,
                descripcion = ?,
                fecha = ?,
                hora = ?
            WHERE id_auditoria = ?
            """;

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(
                        sql
                );

        sentencia.setInt(
                1,
                auditoria.getIdUsuario()
        );

        sentencia.setString(
                2,
                auditoria.getAccion()
        );

        sentencia.setString(
                3,
                auditoria.getDescripcion()
        );

        sentencia.setDate(
                4,
                java.sql.Date.valueOf(
                        auditoria.getFecha()
                )
        );

        sentencia.setTime(
                5,
                java.sql.Time.valueOf(
                        auditoria.getHora()
                )
        );

        sentencia.setInt(
                6,
                auditoria.getIdAuditoria()
        );

        int filasActualizadas =
                sentencia.executeUpdate();

        sentencia.close();

        return filasActualizadas > 0;

    } catch (SQLException e) {

        System.out.println(
                "Error al actualizar la auditoría."
        );

        e.printStackTrace();

        return false;
    }
}
// Método para eliminar una auditoría
public boolean eliminar(int idAuditoria) {

    String sql = """
            DELETE FROM auditoria
            WHERE id_auditoria = ?
            """;

    try {

        PreparedStatement sentencia =
                conexion.prepareStatement(sql);

        sentencia.setInt(
                1,
                idAuditoria
        );

        int filasEliminadas =
                sentencia.executeUpdate();

        sentencia.close();

        return filasEliminadas > 0;

    } catch (SQLException e) {

        System.out.println(
                "Error al eliminar la auditoría."
        );

        e.printStackTrace();

        return false;
    }
}
}