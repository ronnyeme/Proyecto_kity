package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.util.Constantes;

public class UsuarioDAO {

    private Connection conexion;

    public UsuarioDAO() {
        conexion = Conexion.getConexion();
    }

    // ========================================
    // MÉTODO AUXILIAR PARA MAPEAR RESULTSET
    // ========================================

    private Usuario mapearUsuario(ResultSet resultado) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(resultado.getInt("id_usuario"));
        usuario.setUsuario(resultado.getString("usuario"));
        usuario.setContrasena(resultado.getString("contrasena"));
        usuario.setNombres(resultado.getString("nombres"));
        usuario.setCi(resultado.getString("ci"));
        usuario.setApellidoPaterno(resultado.getString("apellido_paterno"));
        usuario.setApellidoMaterno(resultado.getString("apellido_materno"));
        usuario.setTelefono(resultado.getString("telefono"));
        usuario.setCorreo(resultado.getString("correo"));
        usuario.setRol(resultado.getString("rol"));
        usuario.setEstado(resultado.getBoolean("estado"));
        usuario.setFechaRegistro(resultado.getDate("fecha_registro").toLocalDate());
        return usuario;
    }

    // ========================================
    // INSERTAR
    // ========================================

    public boolean insertar(Usuario usuario) {
        String sql = """
                INSERT INTO usuario (
                    usuario,
                    contrasena,
                    nombres,
                    ci,
                    apellido_paterno,
                    apellido_materno,
                    telefono,
                    correo,
                    rol,
                    estado,
                    fecha_registro
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            String rol = (usuario.getRol() != null && !usuario.getRol().isBlank())
                    ? usuario.getRol().trim().toUpperCase()
                    : Constantes.ROL_EMPLEADO;

            sentencia.setString(1, usuario.getUsuario());
            sentencia.setString(2, usuario.getContrasena());
            sentencia.setString(3, usuario.getNombres());
            sentencia.setString(4, usuario.getCi());
            sentencia.setString(5, usuario.getApellidoPaterno());
            sentencia.setString(6, usuario.getApellidoMaterno());
            sentencia.setString(7, usuario.getTelefono());
            sentencia.setString(8, usuario.getCorreo());
            sentencia.setString(9, rol);
            sentencia.setBoolean(10, usuario.isEstado());
            sentencia.setDate(11, java.sql.Date.valueOf(usuario.getFechaRegistro()));

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar el usuario.");
            e.printStackTrace();
            return false;
        }
    }

    // ========================================
    // BUSCAR POR ID
    // ========================================

    public Usuario buscarPorId(int idUsuario) {
        String sql = """
                SELECT *
                FROM usuario
                WHERE id_usuario = ?
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idUsuario);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearUsuario(resultado);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar el usuario.");
            e.printStackTrace();
        }

        return null;
    }

    // ========================================
    // LISTAR
    // ========================================

    public List<Usuario> listar() {
        String sql = """
                SELECT *
                FROM usuario
                ORDER BY id_usuario
                """;

        List<Usuario> listaUsuarios = new ArrayList<>();

        try (PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                listaUsuarios.add(mapearUsuario(resultado));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar los usuarios.");
            e.printStackTrace();
        }

        return listaUsuarios;
    }

    // ========================================
    // ACTUALIZAR
    // ========================================

    public boolean actualizar(Usuario usuario) {
        String sql = """
                UPDATE usuario
                SET usuario = ?,
                    contrasena = ?,
                    nombres = ?,
                    ci = ?,
                    apellido_paterno = ?,
                    apellido_materno = ?,
                    telefono = ?,
                    correo = ?,
                    rol = ?,
                    estado = ?,
                    fecha_registro = ?
                WHERE id_usuario = ?
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            String rol = (usuario.getRol() != null && !usuario.getRol().isBlank())
                    ? usuario.getRol().trim().toUpperCase()
                    : Constantes.ROL_EMPLEADO;

            sentencia.setString(1, usuario.getUsuario());
            sentencia.setString(2, usuario.getContrasena());
            sentencia.setString(3, usuario.getNombres());
            sentencia.setString(4, usuario.getCi());
            sentencia.setString(5, usuario.getApellidoPaterno());
            sentencia.setString(6, usuario.getApellidoMaterno());
            sentencia.setString(7, usuario.getTelefono());
            sentencia.setString(8, usuario.getCorreo());
            sentencia.setString(9, rol);
            sentencia.setBoolean(10, usuario.isEstado());
            sentencia.setDate(11, java.sql.Date.valueOf(usuario.getFechaRegistro()));
            sentencia.setInt(12, usuario.getIdUsuario());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el usuario.");
            e.printStackTrace();
            return false;
        }
    }

    // ========================================
    // ELIMINAR
    // ========================================

    public boolean eliminar(int idUsuario) {
        String sql = """
                DELETE FROM usuario
                WHERE id_usuario = ?
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idUsuario);
            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar el usuario.");
            e.printStackTrace();
            return false;
        }
    }

    // ========================================
    // AUTENTICAR
    // ========================================

    public Usuario autenticar(String nombreUsuario, String contrasena) {
        String sql = """
                SELECT *
                FROM usuario
                WHERE usuario = ?
                  AND contrasena = ?
                  AND estado = 1
                """;

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, nombreUsuario);
            sentencia.setString(2, contrasena);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearUsuario(resultado);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al autenticar al usuario.");
            e.printStackTrace();
        }

        return null;
    }
}