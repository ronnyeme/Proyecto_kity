package bo.edu.kity.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import bo.edu.kity.dao.UsuarioDAO;
import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.servicio.AuditoriaServicio;

public class FrmUsuario extends JInternalFrame {

    // =====================================================
    // COLORES GENERALES
    // =====================================================

    private static final Color COLOR_FONDO =
            new Color(245, 247, 250);

    private static final Color COLOR_PANEL =
            Color.WHITE;

    private static final Color COLOR_TITULO =
            new Color(35, 45, 65);

    private static final Color COLOR_SUBTITULO =
            new Color(90, 100, 115);

    private static final Color COLOR_BORDE =
            new Color(215, 220, 228);

    private static final Color COLOR_CAMPO_BLOQUEADO =
            new Color(238, 241, 245);

    // =====================================================
    // COLORES DE ESTADO
    // =====================================================

    private static final Color VERDE_FONDO =
            new Color(198, 239, 206);

    private static final Color VERDE_TEXTO =
            new Color(0, 97, 0);

    private static final Color ROJO_FONDO =
            new Color(255, 199, 206);

    private static final Color ROJO_TEXTO =
            new Color(156, 0, 6);

    // =====================================================
    // CAMPOS
    // =====================================================

    private final JTextField txtIdUsuario;
    private final JTextField txtUsuario;
    private final JPasswordField txtContrasena;
    private final JTextField txtNombres;
    private final JTextField txtCi;
    private final JTextField txtApellidoPaterno;
    private final JTextField txtApellidoMaterno;
    private final JTextField txtTelefono;
    private final JTextField txtCorreo;

    private final JCheckBox chkEstado;

    // =====================================================
    // BOTONES
    // =====================================================

    private final JButton btnNuevo;
    private final JButton btnGuardar;
    private final JButton btnActualizar;
    private final JButton btnCambiarEstado;
    private final JButton btnBuscar;
    private final JButton btnLimpiar;

    // =====================================================
    // TABLA
    // =====================================================

    private final JTable tablaUsuarios;
    private final DefaultTableModel modeloTabla;

    // =====================================================
    // DAO Y SERVICIO
    // =====================================================

    private final UsuarioDAO usuarioDAO;
    private final AuditoriaServicio auditoriaServicio;
    private final Usuario usuarioAutenticado;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmUsuario(
            Usuario usuarioAutenticado
    ) {

        super(
                "Gestión de Usuarios",
                true,
                true,
                true,
                true
        );

        this.usuarioAutenticado =
                usuarioAutenticado;

        usuarioDAO =
                new UsuarioDAO();

        auditoriaServicio =
                new AuditoriaServicio();

        setSize(
                1100,
                680
        );

        setMinimumSize(
                new Dimension(
                        900,
                        560
                )
        );

        // =================================================
        // CAMPOS
        // =================================================

        txtIdUsuario =
                new JTextField(18);

        txtUsuario =
                new JTextField(18);

        txtContrasena =
                new JPasswordField(18);

        txtNombres =
                new JTextField(18);

        txtCi =
                new JTextField(18);

        txtApellidoPaterno =
                new JTextField(18);

        txtApellidoMaterno =
                new JTextField(18);

        txtTelefono =
                new JTextField(18);

        txtCorreo =
                new JTextField(18);

        txtIdUsuario.setEditable(
                false
        );

        aplicarEstiloCampoBloqueado(
                txtIdUsuario
        );

        // =================================================
        // ESTADO
        // =================================================

        chkEstado =
                new JCheckBox(
                        "Activo"
                );

        chkEstado.setSelected(
                true
        );

        chkEstado.setOpaque(
                false
        );

        chkEstado.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        // =================================================
        // BOTONES
        // =================================================

        btnNuevo =
                new JButton(
                        "Nuevo"
                );

        btnGuardar =
                new JButton(
                        "Guardar"
                );

        btnActualizar =
                new JButton(
                        "Actualizar"
                );

        btnCambiarEstado =
                new JButton(
                        "Activar / Inactivar"
                );

        btnBuscar =
                new JButton(
                        "Buscar"
                );

        btnLimpiar =
                new JButton(
                        "Limpiar"
                );

        configurarBoton(
                btnNuevo
        );

        configurarBoton(
                btnGuardar
        );

        configurarBoton(
                btnActualizar
        );

        configurarBoton(
                btnCambiarEstado
        );

        configurarBoton(
                btnBuscar
        );

        configurarBoton(
                btnLimpiar
        );

        // =================================================
        // TABLA
        // =================================================

        modeloTabla =
                new DefaultTableModel(
                        new Object[]{
                                "ID",
                                "Usuario",
                                "Nombres",
                                "C.I.",
                                "Apellido paterno",
                                "Apellido materno",
                                "Teléfono",
                                "Correo",
                                "Estado",
                                "Fecha registro"
                        },
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };

        tablaUsuarios =
                new JTable(
                        modeloTabla
                );

        tablaUsuarios.setSelectionMode(
                ListSelectionModel
                        .SINGLE_SELECTION
        );

        tablaUsuarios.setAutoCreateRowSorter(
                true
        );

        configurarTabla();

        construirInterfaz();

        configurarEventos();

        cargarUsuarios();

        limpiarFormulario();
    }

    // =====================================================
    // INTERFAZ
    // =====================================================

    private void construirInterfaz() {

        JPanel panelPrincipal =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        panelPrincipal.setBackground(
                COLOR_FONDO
        );

        panelPrincipal.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        // =================================================
        // ENCABEZADO
        // =================================================

        JPanel panelEncabezado =
                crearPanelEncabezado();

        panelPrincipal.add(
                panelEncabezado,
                BorderLayout.NORTH
        );

        // =================================================
        // CENTRO
        // =================================================

        JPanel panelCentro =
                new JPanel(
                        new BorderLayout(
                                10,
                                12
                        )
                );

        panelCentro.setOpaque(
                false
        );

        JPanel panelFormulario =
                crearPanelFormulario();

        JPanel panelBotones =
                crearPanelBotones();

        JPanel panelSuperior =
                new JPanel(
                        new BorderLayout(
                                0,
                                10
                        )
                );

        panelSuperior.setOpaque(
                false
        );

        panelSuperior.add(
                panelFormulario,
                BorderLayout.CENTER
        );

        panelSuperior.add(
                panelBotones,
                BorderLayout.SOUTH
        );

        panelCentro.add(
                panelSuperior,
                BorderLayout.NORTH
        );

        // =================================================
        // TABLA
        // =================================================

        JScrollPane scrollTabla =
                new JScrollPane(
                        tablaUsuarios
                );

        scrollTabla.setPreferredSize(
                new Dimension(
                        1000,
                        320
                )
        );

        scrollTabla.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        " Usuarios registrados "
                )
        );

        scrollTabla
                .getViewport()
                .setBackground(
                        Color.WHITE
                );

        panelCentro.add(
                scrollTabla,
                BorderLayout.CENTER
        );

        panelPrincipal.add(
                panelCentro,
                BorderLayout.CENTER
        );

        // =================================================
        // SCROLL GENERAL
        // =================================================

        JScrollPane scrollGeneral =
                new JScrollPane(
                        panelPrincipal
                );

        scrollGeneral.setBorder(
                null
        );

        scrollGeneral.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollGeneral.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        scrollGeneral
                .getVerticalScrollBar()
                .setUnitIncrement(
                        16
                );

        scrollGeneral
                .getHorizontalScrollBar()
                .setUnitIncrement(
                        16
                );

        scrollGeneral
                .getViewport()
                .setBackground(
                        COLOR_FONDO
                );

        setContentPane(
                scrollGeneral
        );
    }

    // =====================================================
    // ENCABEZADO
    // =====================================================

    private JPanel crearPanelEncabezado() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        panel.setBackground(
                COLOR_PANEL
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        new EmptyBorder(
                                12,
                                18,
                                12,
                                18
                        )
                )
        );

        JPanel textos =
                new JPanel(
                        new GridBagLayout()
                );

        textos.setOpaque(
                false
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor =
                GridBagConstraints.WEST;

        JLabel lblTitulo =
                new JLabel(
                        "GESTIÓN DE USUARIOS"
                );

        lblTitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        20
                )
        );

        lblTitulo.setForeground(
                COLOR_TITULO
        );

        textos.add(
                lblTitulo,
                gbc
        );

        gbc.gridy = 1;

        JLabel lblSubtitulo =
                new JLabel(
                        "Administración de usuarios y acceso al sistema"
                );

        lblSubtitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        lblSubtitulo.setForeground(
                COLOR_SUBTITULO
        );

        textos.add(
                lblSubtitulo,
                gbc
        );

        panel.add(
                textos,
                BorderLayout.WEST
        );

        return panel;
    }

    // =====================================================
    // PANEL FORMULARIO
    // =====================================================

    private JPanel crearPanelFormulario() {

        JPanel panel =
                new JPanel(
                        new GridBagLayout()
                );

        panel.setBackground(
                COLOR_PANEL
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        new EmptyBorder(
                                15,
                                18,
                                15,
                                18
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        6,
                        10,
                        6,
                        10
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        // =================================================
        // CREDENCIALES
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.weightx = 1;

        panel.add(
                crearTituloSeccion(
                        "Credenciales"
                ),
                gbc
        );

        gbc.gridwidth = 1;

        agregarCampo(
                panel,
                gbc,
                0,
                1,
                "ID:",
                txtIdUsuario
        );

        agregarCampo(
                panel,
                gbc,
                2,
                1,
                "Usuario:",
                txtUsuario
        );

        agregarCampoPassword(
                panel,
                gbc,
                0,
                2,
                "Contraseña:",
                txtContrasena
        );

        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.weightx = 0;

        panel.add(
                crearLabel(
                        "Estado:"
                ),
                gbc
        );

        gbc.gridx = 3;
        gbc.weightx = 1;

        panel.add(
                chkEstado,
                gbc
        );

        // =================================================
        // DATOS PERSONALES
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 4;

        JLabel lblDatos =
                crearTituloSeccion(
                        "Datos personales"
                );

        lblDatos.setBorder(
                new EmptyBorder(
                        12,
                        0,
                        2,
                        0
                )
        );

        panel.add(
                lblDatos,
                gbc
        );

        gbc.gridwidth = 1;

        agregarCampo(
                panel,
                gbc,
                0,
                4,
                "Nombres:",
                txtNombres
        );

        agregarCampo(
                panel,
                gbc,
                2,
                4,
                "C.I.:",
                txtCi
        );

        agregarCampo(
                panel,
                gbc,
                0,
                5,
                "Apellido paterno:",
                txtApellidoPaterno
        );

        agregarCampo(
                panel,
                gbc,
                2,
                5,
                "Apellido materno:",
                txtApellidoMaterno
        );

        agregarCampo(
                panel,
                gbc,
                0,
                6,
                "Teléfono:",
                txtTelefono
        );

        agregarCampo(
                panel,
                gbc,
                2,
                6,
                "Correo:",
                txtCorreo
        );

        return panel;
    }

    // =====================================================
    // PANEL BOTONES
    // =====================================================

    private JPanel crearPanelBotones() {

        JPanel panel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                10,
                                6
                        )
                );

        panel.setOpaque(
                false
        );

        panel.add(
                btnNuevo
        );

        panel.add(
                btnGuardar
        );

        panel.add(
                btnActualizar
        );

        panel.add(
                btnCambiarEstado
        );

        panel.add(
                btnBuscar
        );

        panel.add(
                btnLimpiar
        );

        return panel;
    }

    // =====================================================
    // ESTILOS
    // =====================================================

    private JLabel crearTituloSeccion(
            String texto
    ) {

        JLabel label =
                new JLabel(
                        texto
                );

        label.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        14
                )
        );

        label.setForeground(
                COLOR_TITULO
        );

        return label;
    }

    private JLabel crearLabel(
            String texto
    ) {

        JLabel label =
                new JLabel(
                        texto
                );

        label.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        return label;
    }

    private void agregarCampo(
            JPanel panel,
            GridBagConstraints gbc,
            int columna,
            int fila,
            String texto,
            JTextField campo
    ) {

        gbc.gridx =
                columna;

        gbc.gridy =
                fila;

        gbc.gridwidth =
                1;

        gbc.weightx =
                0;

        panel.add(
                crearLabel(
                        texto
                ),
                gbc
        );

        gbc.gridx =
                columna + 1;

        gbc.weightx =
                1;

        campo.setPreferredSize(
                new Dimension(
                        190,
                        30
                )
        );

        panel.add(
                campo,
                gbc
        );
    }

    private void agregarCampoPassword(
            JPanel panel,
            GridBagConstraints gbc,
            int columna,
            int fila,
            String texto,
            JPasswordField campo
    ) {

        gbc.gridx =
                columna;

        gbc.gridy =
                fila;

        gbc.gridwidth =
                1;

        gbc.weightx =
                0;

        panel.add(
                crearLabel(
                        texto
                ),
                gbc
        );

        gbc.gridx =
                columna + 1;

        gbc.weightx =
                1;

        campo.setPreferredSize(
                new Dimension(
                        190,
                        30
                )
        );

        panel.add(
                campo,
                gbc
        );
    }

    private void aplicarEstiloCampoBloqueado(
            JTextField campo
    ) {

        campo.setBackground(
                COLOR_CAMPO_BLOQUEADO
        );

        campo.setForeground(
                new Color(
                        80,
                        85,
                        95
                )
        );
    }

    private void configurarBoton(
            JButton boton
    ) {

        boton.setPreferredSize(
                new Dimension(
                        140,
                        34
                )
        );

        boton.setFocusPainted(
                false
        );

        boton.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );
    }

    // =====================================================
    // TABLA
    // =====================================================

    private void configurarTabla() {

        tablaUsuarios.setRowHeight(
                30
        );

        tablaUsuarios.setFillsViewportHeight(
                true
        );

        tablaUsuarios.setGridColor(
                new Color(
                        225,
                        228,
                        233
                )
        );

        tablaUsuarios.setShowHorizontalLines(
                true
        );

        tablaUsuarios.setShowVerticalLines(
                false
        );

        JTableHeader encabezado =
                tablaUsuarios
                        .getTableHeader();

        encabezado.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        encabezado.setPreferredSize(
                new Dimension(
                        encabezado
                                .getPreferredSize()
                                .width,
                        32
                )
        );

        // =================================================
        // SEMÁFORO ESTADO
        // columna 8
        // =================================================

        tablaUsuarios
                .getColumnModel()
                .getColumn(8)
                .setCellRenderer(
                        new EstadoUsuarioRenderer()
                );

        // =================================================
        // CENTRAR ALGUNAS COLUMNAS
        // =================================================

        DefaultTableCellRenderer centro =
                new DefaultTableCellRenderer();

        centro.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        int[] columnasCentro = {
                0,
                1,
                3,
                6,
                9
        };

        for (
                int columna
                : columnasCentro
        ) {

            tablaUsuarios
                    .getColumnModel()
                    .getColumn(
                            columna
                    )
                    .setCellRenderer(
                            centro
                    );
        }

        // =================================================
        // ANCHOS
        // =================================================

        tablaUsuarios
                .getColumnModel()
                .getColumn(0)
                .setPreferredWidth(
                        45
                );

        tablaUsuarios
                .getColumnModel()
                .getColumn(1)
                .setPreferredWidth(
                        90
                );

        tablaUsuarios
                .getColumnModel()
                .getColumn(2)
                .setPreferredWidth(
                        130
                );

        tablaUsuarios
                .getColumnModel()
                .getColumn(4)
                .setPreferredWidth(
                        120
                );

        tablaUsuarios
                .getColumnModel()
                .getColumn(5)
                .setPreferredWidth(
                        120
                );

        tablaUsuarios
                .getColumnModel()
                .getColumn(7)
                .setPreferredWidth(
                        170
                );

        tablaUsuarios
                .getColumnModel()
                .getColumn(8)
                .setPreferredWidth(
                        100
                );
    }

    // =====================================================
    // RENDERER ESTADO
    // =====================================================

    private class EstadoUsuarioRenderer
            extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table,
                Object value,
                boolean isSelected,
                boolean hasFocus,
                int row,
                int column
        ) {

            Component componente =
                    super.getTableCellRendererComponent(
                            table,
                            value,
                            isSelected,
                            hasFocus,
                            row,
                            column
                    );

            String estado =
                    value == null
                            ? ""
                            : value
                                    .toString()
                                    .toUpperCase();

            setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            setFont(
                    getFont()
                            .deriveFont(
                                    Font.BOLD
                            )
            );

            setText(
                    estado
            );

            if (isSelected) {

                componente.setBackground(
                        table
                                .getSelectionBackground()
                );

                componente.setForeground(
                        table
                                .getSelectionForeground()
                );

                return componente;
            }

            switch (estado) {

                case "ACTIVO":

                    componente.setBackground(
                            VERDE_FONDO
                    );

                    componente.setForeground(
                            VERDE_TEXTO
                    );

                    break;

                case "INACTIVO":

                    componente.setBackground(
                            ROJO_FONDO
                    );

                    componente.setForeground(
                            ROJO_TEXTO
                    );

                    break;

                default:

                    componente.setBackground(
                            Color.WHITE
                    );

                    componente.setForeground(
                            Color.BLACK
                    );

                    break;
            }

            return componente;
        }
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {

        btnNuevo.addActionListener(
                e -> limpiarFormulario()
        );

        btnGuardar.addActionListener(
                e -> guardarUsuario()
        );

        btnActualizar.addActionListener(
                e -> actualizarUsuario()
        );

        btnCambiarEstado.addActionListener(
                e -> cambiarEstadoUsuario()
        );

        btnBuscar.addActionListener(
                e -> buscarUsuario()
        );

        btnLimpiar.addActionListener(
                e -> limpiarFormulario()
        );

        tablaUsuarios
                .getSelectionModel()
                .addListSelectionListener(
                        e -> {

                            if (!e.getValueIsAdjusting()) {

                                cargarUsuarioSeleccionado();
                            }
                        }
                );
    }

    // =====================================================
    // GUARDAR
    // =====================================================

    private void guardarUsuario() {

        if (!validarFormulario(true)) {

            return;
        }

        Usuario usuario =
                obtenerUsuarioFormulario();

        boolean resultado =
                usuarioDAO.insertar(
                        usuario
                );

        if (resultado) {

            auditoriaServicio.registrar(
                    usuarioAutenticado
                            .getIdUsuario(),
                    "REGISTRAR_USUARIO",
                    "Registró al usuario "
                            + usuario
                                    .getUsuario()
                            + " - "
                            + usuario
                                    .getNombres()
                            + " "
                            + usuario
                                    .getApellidoPaterno()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario registrado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarUsuarios();

            limpiarFormulario();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el usuario.\n"
                            + "Verifique que el nombre "
                            + "de usuario no esté duplicado.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // ACTUALIZAR
    // =====================================================

    private void actualizarUsuario() {

        if (
                txtIdUsuario
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un usuario "
                            + "de la tabla.",
                    "Usuario no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!validarFormulario(false)) {

            return;
        }

        int idUsuario =
                Integer.parseInt(
                        txtIdUsuario
                                .getText()
                                .trim()
                );

        Usuario usuarioActual =
                usuarioDAO.buscarPorId(
                        idUsuario
                );

        if (usuarioActual == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "El usuario ya no existe.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            cargarUsuarios();

            limpiarFormulario();

            return;
        }

        Usuario usuario =
                obtenerUsuarioFormulario();

        usuario.setIdUsuario(
                idUsuario
        );

        // Si no escribe nueva contraseña,
        // se conserva la existente.
        String nuevaContrasena =
                new String(
                        txtContrasena
                                .getPassword()
                ).trim();

        if (nuevaContrasena.isBlank()) {

            usuario.setContrasena(
                    usuarioActual
                            .getContrasena()
            );
        }

        usuario.setFechaRegistro(
                usuarioActual
                        .getFechaRegistro()
        );

        boolean resultado =
                usuarioDAO.actualizar(
                        usuario
                );

        if (resultado) {

            auditoriaServicio.registrar(
                    usuarioAutenticado
                            .getIdUsuario(),
                    "ACTUALIZAR_USUARIO",
                    "Actualizó los datos "
                            + "del usuario "
                            + usuario
                                    .getUsuario()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario actualizado correctamente.",
                    "Actualización exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarUsuarios();

            limpiarFormulario();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo actualizar "
                            + "el usuario.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // CAMBIAR ESTADO
    // =====================================================

    private void cambiarEstadoUsuario() {

        if (
                txtIdUsuario
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un usuario "
                            + "de la tabla.",
                    "Usuario no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int idUsuario =
                Integer.parseInt(
                        txtIdUsuario
                                .getText()
                                .trim()
                );

        Usuario usuario =
                usuarioDAO.buscarPorId(
                        idUsuario
                );

        if (usuario == null) {

            return;
        }

        boolean nuevoEstado =
                !usuario.isEstado();

        String mensaje =
                nuevoEstado
                        ? "¿Desea activar este usuario?"
                        : "¿Desea inactivar este usuario?";

        int respuesta =
                JOptionPane.showConfirmDialog(
                        this,
                        mensaje,
                        "Confirmar cambio",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                respuesta
                        != JOptionPane.YES_OPTION
        ) {

            return;
        }

        usuario.setEstado(
                nuevoEstado
        );

        boolean resultado =
                usuarioDAO.actualizar(
                        usuario
                );

        if (resultado) {

            auditoriaServicio.registrar(
                    usuarioAutenticado
                            .getIdUsuario(),

                    nuevoEstado
                            ? "ACTIVAR_USUARIO"
                            : "INACTIVAR_USUARIO",

                    (
                            nuevoEstado
                                    ? "Activó"
                                    : "Inactivó"
                    )
                            + " al usuario "
                            + usuario
                                    .getUsuario()
            );

            JOptionPane.showMessageDialog(
                    this,
                    nuevoEstado
                            ? "Usuario activado correctamente."
                            : "Usuario inactivado correctamente.",
                    "Estado actualizado",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarUsuarios();

            limpiarFormulario();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo cambiar "
                            + "el estado del usuario.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // BUSCAR
    // =====================================================

    private void buscarUsuario() {

        String nombreUsuario =
                JOptionPane.showInputDialog(
                        this,
                        "Ingrese el nombre de usuario:",
                        "Buscar usuario",
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                nombreUsuario == null
                || nombreUsuario.isBlank()
        ) {

            return;
        }

        for (
                Usuario usuario
                : usuarioDAO.listar()
        ) {

            if (
                    usuario
                            .getUsuario()
                            .equalsIgnoreCase(
                                    nombreUsuario.trim()
                            )
            ) {

                cargarUsuarioEnFormulario(
                        usuario
                );

                seleccionarFila(
                        usuario.getIdUsuario()
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "No se encontró un usuario "
                        + "con ese nombre.",
                "Sin resultados",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =====================================================
    // VALIDAR
    // =====================================================

    private boolean validarFormulario(
            boolean contrasenaObligatoria
    ) {

        if (
                txtUsuario
                        .getText()
                        .isBlank()
                || txtNombres
                        .getText()
                        .isBlank()
                || txtCi
                        .getText()
                        .isBlank()
                || txtApellidoPaterno
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario, nombres, C.I. "
                            + "y apellido paterno "
                            + "son obligatorios.",
                    "Campos obligatorios",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        String ci =
                txtCi
                        .getText()
                        .trim();

        if (
                !ci.matches(
                        "[A-Za-z0-9.-]+"
                )
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "El C.I. contiene "
                            + "caracteres no válidos.",
                    "Dato incorrecto",
                    JOptionPane.WARNING_MESSAGE
            );

            txtCi.requestFocus();

            return false;
        }

        String contrasena =
                new String(
                        txtContrasena
                                .getPassword()
                );

        if (
                contrasenaObligatoria
                && contrasena.isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "La contraseña es obligatoria.",
                    "Campo obligatorio",
                    JOptionPane.WARNING_MESSAGE
            );

            txtContrasena.requestFocus();

            return false;
        }

        String correo =
                txtCorreo
                        .getText()
                        .trim();

        if (
                !correo.isBlank()
                && !correo.matches(
                        "^[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$"
                )
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "El correo electrónico "
                            + "no es válido.",
                    "Dato incorrecto",
                    JOptionPane.WARNING_MESSAGE
            );

            txtCorreo.requestFocus();

            return false;
        }

        return true;
    }

    // =====================================================
    // OBTENER USUARIO
    // =====================================================

    private Usuario obtenerUsuarioFormulario() {

        Usuario usuario =
                new Usuario();

        usuario.setUsuario(
                txtUsuario
                        .getText()
                        .trim()
        );

        usuario.setContrasena(
                new String(
                        txtContrasena
                                .getPassword()
                )
        );

        usuario.setNombres(
                txtNombres
                        .getText()
                        .trim()
        );

        usuario.setCi(
                txtCi
                        .getText()
                        .trim()
        );

        usuario.setApellidoPaterno(
                txtApellidoPaterno
                        .getText()
                        .trim()
        );

        usuario.setApellidoMaterno(
                convertirVacioEnNull(
                        txtApellidoMaterno
                                .getText()
                )
        );

        usuario.setTelefono(
                convertirVacioEnNull(
                        txtTelefono
                                .getText()
                )
        );

        usuario.setCorreo(
                convertirVacioEnNull(
                        txtCorreo
                                .getText()
                )
        );

        usuario.setEstado(
                chkEstado
                        .isSelected()
        );

        usuario.setFechaRegistro(
                LocalDate.now()
        );

        return usuario;
    }

    // =====================================================
    // CARGAR USUARIOS
    // ÚLTIMO → PRIMERO
    // =====================================================

    private void cargarUsuarios() {

        modeloTabla.setRowCount(
                0
        );

        List<Usuario> usuarios =
                usuarioDAO.listar();

        for (
                int i = usuarios.size() - 1;
                i >= 0;
                i--
        ) {

            Usuario usuario =
                    usuarios.get(i);

            modeloTabla.addRow(
                    new Object[]{
                            usuario
                                    .getIdUsuario(),

                            usuario
                                    .getUsuario(),

                            usuario
                                    .getNombres(),

                            usuario
                                    .getCi(),

                            usuario
                                    .getApellidoPaterno(),

                            usuario
                                    .getApellidoMaterno(),

                            usuario
                                    .getTelefono(),

                            usuario
                                    .getCorreo(),

                            usuario.isEstado()
                                    ? "ACTIVO"
                                    : "INACTIVO",

                            usuario
                                    .getFechaRegistro()
                    }
            );
        }
    }

    // =====================================================
    // USUARIO SELECCIONADO
    // =====================================================

    private void cargarUsuarioSeleccionado() {

        int filaVista =
                tablaUsuarios
                        .getSelectedRow();

        if (filaVista < 0) {

            actualizarEstadoBotones();

            return;
        }

        int filaModelo =
                tablaUsuarios
                        .convertRowIndexToModel(
                                filaVista
                        );

        int idUsuario =
                Integer.parseInt(
                        modeloTabla
                                .getValueAt(
                                        filaModelo,
                                        0
                                )
                                .toString()
                );

        Usuario usuario =
                usuarioDAO.buscarPorId(
                        idUsuario
                );

        if (usuario != null) {

            cargarUsuarioEnFormulario(
                    usuario
            );
        }
    }

    // =====================================================
    // CARGAR EN FORMULARIO
    // =====================================================

    private void cargarUsuarioEnFormulario(
            Usuario usuario
    ) {

        txtIdUsuario.setText(
                String.valueOf(
                        usuario.getIdUsuario()
                )
        );

        txtUsuario.setText(
                valorSeguro(
                        usuario.getUsuario()
                )
        );

        /*
         * No mostramos la contraseña almacenada.
         * Si el campo queda vacío al actualizar,
         * se conservará la contraseña actual.
         */
        txtContrasena.setText("");

        txtNombres.setText(
                valorSeguro(
                        usuario.getNombres()
                )
        );

        txtCi.setText(
                valorSeguro(
                        usuario.getCi()
                )
        );

        txtApellidoPaterno.setText(
                valorSeguro(
                        usuario.getApellidoPaterno()
                )
        );

        txtApellidoMaterno.setText(
                valorSeguro(
                        usuario.getApellidoMaterno()
                )
        );

        txtTelefono.setText(
                valorSeguro(
                        usuario.getTelefono()
                )
        );

        txtCorreo.setText(
                valorSeguro(
                        usuario.getCorreo()
                )
        );

        chkEstado.setSelected(
                usuario.isEstado()
        );

        actualizarEstadoBotones();
    }

    // =====================================================
    // SELECCIONAR FILA
    // =====================================================

    private void seleccionarFila(
            int idUsuario
    ) {

        for (
                int fila = 0;
                fila < modeloTabla
                        .getRowCount();
                fila++
        ) {

            int idTabla =
                    Integer.parseInt(
                            modeloTabla
                                    .getValueAt(
                                            fila,
                                            0
                                    )
                                    .toString()
                    );

            if (
                    idTabla == idUsuario
            ) {

                int filaVista =
                        tablaUsuarios
                                .convertRowIndexToView(
                                        fila
                                );

                tablaUsuarios
                        .setRowSelectionInterval(
                                filaVista,
                                filaVista
                        );

                tablaUsuarios
                        .scrollRectToVisible(
                                tablaUsuarios
                                        .getCellRect(
                                                filaVista,
                                                0,
                                                true
                                        )
                        );

                break;
            }
        }
    }

    // =====================================================
    // LIMPIAR
    // =====================================================

    private void limpiarFormulario() {

        txtIdUsuario.setText("");

        txtUsuario.setText("");

        txtContrasena.setText("");

        txtNombres.setText("");

        txtCi.setText("");

        txtApellidoPaterno.setText("");

        txtApellidoMaterno.setText("");

        txtTelefono.setText("");

        txtCorreo.setText("");

        chkEstado.setSelected(
                true
        );

        tablaUsuarios.clearSelection();

        actualizarEstadoBotones();

        txtUsuario.requestFocus();
    }

    // =====================================================
    // UTILIDADES
    // =====================================================

    private String convertirVacioEnNull(
            String valor
    ) {

        if (
                valor == null
                || valor.trim().isBlank()
        ) {

            return null;
        }

        return valor.trim();
    }

    private String valorSeguro(
            String valor
    ) {

        return valor == null
                ? ""
                : valor;
    }

    // =====================================================
    // ESTADO DE BOTONES
    // =====================================================

    private void actualizarEstadoBotones() {

        boolean seleccionado =
                !txtIdUsuario
                        .getText()
                        .isBlank();

        btnGuardar.setEnabled(
                !seleccionado
        );

        btnActualizar.setEnabled(
                seleccionado
        );

        btnCambiarEstado.setEnabled(
                seleccionado
        );
    }
}