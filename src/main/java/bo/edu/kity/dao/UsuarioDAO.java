package bo.edu.kity.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Usuario;

public class UsuarioDAO {

    private Connection conexion;

    public UsuarioDAO() {

        conexion =
                Conexion.getConexion();
    }

    // ========================================
    // INSERTAR
    // ========================================

    public boolean insertar(
            Usuario usuario
    ) {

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
                    estado,
                    fecha_registro
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            sentencia.setString(
                    1,
                    usuario.getUsuario()
            );

            sentencia.setString(
                    2,
                    usuario.getContrasena()
            );

            sentencia.setString(
                    3,
                    usuario.getNombres()
            );

            sentencia.setString(
                    4,
                    usuario.getCi()
            );

            sentencia.setString(
                    5,
                    usuario.getApellidoPaterno()
            );

            sentencia.setString(
                    6,
                    usuario.getApellidoMaterno()
            );

            sentencia.setString(
                    7,
                    usuario.getTelefono()
            );

            sentencia.setString(
                    8,
                    usuario.getCorreo()
            );

            sentencia.setBoolean(
                    9,
                    usuario.isEstado()
            );

            sentencia.setDate(
                    10,
                    java.sql.Date.valueOf(
                            usuario.getFechaRegistro()
                    )
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al insertar el usuario."
            );

            e.printStackTrace();

            return false;
        }
    }

    // ========================================
    // BUSCAR POR ID
    // ========================================

    public Usuario buscarPorId(
            int idUsuario
    ) {

        String sql = """
                SELECT *
                FROM usuario
                WHERE id_usuario = ?
                """;

        Usuario usuario = null;

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            sentencia.setInt(
                    1,
                    idUsuario
            );

            ResultSet resultado =
                    sentencia.executeQuery();

            if (resultado.next()) {

                usuario =
                        new Usuario();

                usuario.setIdUsuario(
                        resultado.getInt(
                                "id_usuario"
                        )
                );

                usuario.setUsuario(
                        resultado.getString(
                                "usuario"
                        )
                );

                usuario.setContrasena(
                        resultado.getString(
                                "contrasena"
                        )
                );

                usuario.setNombres(
                        resultado.getString(
                                "nombres"
                        )
                );

                usuario.setCi(
                        resultado.getString(
                                "ci"
                        )
                );

                usuario.setApellidoPaterno(
                        resultado.getString(
                                "apellido_paterno"
                        )
                );

                usuario.setApellidoMaterno(
                        resultado.getString(
                                "apellido_materno"
                        )
                );

                usuario.setTelefono(
                        resultado.getString(
                                "telefono"
                        )
                );

                usuario.setCorreo(
                        resultado.getString(
                                "correo"
                        )
                );

                usuario.setEstado(
                        resultado.getBoolean(
                                "estado"
                        )
                );

                usuario.setFechaRegistro(
                        resultado.getDate(
                                "fecha_registro"
                        ).toLocalDate()
                );
            }

            resultado.close();
            sentencia.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error al buscar el usuario."
            );

            e.printStackTrace();
        }

        return usuario;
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

        List<Usuario> listaUsuarios =
                new ArrayList<>();

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            ResultSet resultado =
                    sentencia.executeQuery();

            while (resultado.next()) {

                Usuario usuario =
                        new Usuario();

                usuario.setIdUsuario(
                        resultado.getInt(
                                "id_usuario"
                        )
                );

                usuario.setUsuario(
                        resultado.getString(
                                "usuario"
                        )
                );

                usuario.setContrasena(
                        resultado.getString(
                                "contrasena"
                        )
                );

                usuario.setNombres(
                        resultado.getString(
                                "nombres"
                        )
                );

                usuario.setCi(
                        resultado.getString(
                                "ci"
                        )
                );

                usuario.setApellidoPaterno(
                        resultado.getString(
                                "apellido_paterno"
                        )
                );

                usuario.setApellidoMaterno(
                        resultado.getString(
                                "apellido_materno"
                        )
                );

                usuario.setTelefono(
                        resultado.getString(
                                "telefono"
                        )
                );

                usuario.setCorreo(
                        resultado.getString(
                                "correo"
                        )
                );

                usuario.setEstado(
                        resultado.getBoolean(
                                "estado"
                        )
                );

                usuario.setFechaRegistro(
                        resultado.getDate(
                                "fecha_registro"
                        ).toLocalDate()
                );

                listaUsuarios.add(
                        usuario
                );
            }

            resultado.close();
            sentencia.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error al listar los usuarios."
            );

            e.printStackTrace();
        }

        return listaUsuarios;
    }

    // ========================================
    // ACTUALIZAR
    // ========================================

    public boolean actualizar(
            Usuario usuario
    ) {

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
                    estado = ?,
                    fecha_registro = ?
                WHERE id_usuario = ?
                """;

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            sentencia.setString(
                    1,
                    usuario.getUsuario()
            );

            sentencia.setString(
                    2,
                    usuario.getContrasena()
            );

            sentencia.setString(
                    3,
                    usuario.getNombres()
            );

            sentencia.setString(
                    4,
                    usuario.getCi()
            );

            sentencia.setString(
                    5,
                    usuario.getApellidoPaterno()
            );

            sentencia.setString(
                    6,
                    usuario.getApellidoMaterno()
            );

            sentencia.setString(
                    7,
                    usuario.getTelefono()
            );

            sentencia.setString(
                    8,
                    usuario.getCorreo()
            );

            sentencia.setBoolean(
                    9,
                    usuario.isEstado()
            );

            sentencia.setDate(
                    10,
                    java.sql.Date.valueOf(
                            usuario.getFechaRegistro()
                    )
            );

            sentencia.setInt(
                    11,
                    usuario.getIdUsuario()
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al actualizar el usuario."
            );

            e.printStackTrace();

            return false;
        }
    }

    // ========================================
    // ELIMINAR
    // ========================================

    public boolean eliminar(
            int idUsuario
    ) {

        String sql = """
                DELETE FROM usuario
                WHERE id_usuario = ?
                """;

        try {

            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    );

            sentencia.setInt(
                    1,
                    idUsuario
            );

            int filasAfectadas =
                    sentencia.executeUpdate();

            sentencia.close();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error al eliminar el usuario."
            );

            e.printStackTrace();

            return false;
        }
    }

    // ========================================
    // AUTENTICAR
    // ========================================

    public Usuario autenticar(
            String nombreUsuario,
            String contrasena
    ) {

        String sql = """
                SELECT *
                FROM usuario
                WHERE usuario = ?
                  AND contrasena = ?
                  AND estado = 1
                """;

        Usuario usuarioEncontrado =
                null;

        try (
            PreparedStatement sentencia =
                    conexion.prepareStatement(
                            sql
                    )
        ) {

            sentencia.setString(
                    1,
                    nombreUsuario
            );

            sentencia.setString(
                    2,
                    contrasena
            );

            try (
                ResultSet resultado =
                        sentencia.executeQuery()
            ) {

                if (resultado.next()) {

                    usuarioEncontrado =
                            new Usuario();

                    usuarioEncontrado.setIdUsuario(
                            resultado.getInt(
                                    "id_usuario"
                            )
                    );

                    usuarioEncontrado.setUsuario(
                            resultado.getString(
                                    "usuario"
                            )
                    );

                    usuarioEncontrado.setContrasena(
                            resultado.getString(
                                    "contrasena"
                            )
                    );

                    usuarioEncontrado.setNombres(
                            resultado.getString(
                                    "nombres"
                            )
                    );

                    usuarioEncontrado.setCi(
                            resultado.getString(
                                    "ci"
                            )
                    );

                    usuarioEncontrado.setApellidoPaterno(
                            resultado.getString(
                                    "apellido_paterno"
                            )
                    );

                    usuarioEncontrado.setApellidoMaterno(
                            resultado.getString(
                                    "apellido_materno"
                            )
                    );

                    usuarioEncontrado.setTelefono(
                            resultado.getString(
                                    "telefono"
                            )
                    );

                    usuarioEncontrado.setCorreo(
                            resultado.getString(
                                    "correo"
                            )
                    );

                    usuarioEncontrado.setEstado(
                            resultado.getBoolean(
                                    "estado"
                            )
                    );

                    usuarioEncontrado.setFechaRegistro(
                            resultado.getDate(
                                    "fecha_registro"
                            ).toLocalDate()
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error al autenticar al usuario."
            );

            e.printStackTrace();
        }

        return usuarioEncontrado;
    }
}