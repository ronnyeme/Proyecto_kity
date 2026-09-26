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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import bo.edu.kity.dao.ClienteDAO;
import bo.edu.kity.modelo.Cliente;
import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.servicio.AuditoriaServicio;

public class FrmCliente extends JInternalFrame {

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

    private final JTextField txtIdCliente;
    private final JTextField txtCi;
    private final JTextField txtNombres;
    private final JTextField txtApellidoPaterno;
    private final JTextField txtApellidoMaterno;
    private final JTextField txtTelefono;
    private final JTextField txtDireccion;
    private final JTextField txtCorreo;

    private final JCheckBox chkEstado;

    // =====================================================
    // BOTONES
    // =====================================================

    private final JButton btnNuevo;
    private final JButton btnGuardar;
    private final JButton btnActualizar;
    private final JButton btnEliminar;
    private final JButton btnBuscar;
    private final JButton btnLimpiar;

    // =====================================================
    // TABLA
    // =====================================================

    private final JTable tablaClientes;
    private final DefaultTableModel modeloTabla;

    // =====================================================
    // DAO Y SERVICIOS
    // =====================================================

    private final ClienteDAO clienteDAO;
    private final AuditoriaServicio auditoriaServicio;
    private final Usuario usuarioAutenticado;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmCliente(
            Usuario usuarioAutenticado
    ) {

        super(
                "Gestión de Clientes",
                true,
                true,
                true,
                true
        );

        this.usuarioAutenticado =
                usuarioAutenticado;

        clienteDAO =
                new ClienteDAO();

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

        txtIdCliente =
                new JTextField(18);

        txtCi =
                new JTextField(18);

        txtNombres =
                new JTextField(18);

        txtApellidoPaterno =
                new JTextField(18);

        txtApellidoMaterno =
                new JTextField(18);

        txtTelefono =
                new JTextField(18);

        txtDireccion =
                new JTextField(18);

        txtCorreo =
                new JTextField(18);

        txtIdCliente.setEditable(
                false
        );

        aplicarEstiloCampoBloqueado(
                txtIdCliente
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

        btnEliminar =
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
                btnEliminar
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
                                "CI",
                                "Nombres",
                                "Apellido paterno",
                                "Apellido materno",
                                "Teléfono",
                                "Dirección",
                                "Correo",
                                "Estado",
                                "Fecha"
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

        tablaClientes =
                new JTable(
                        modeloTabla
                );

        tablaClientes.setSelectionMode(
                ListSelectionModel
                        .SINGLE_SELECTION
        );

        tablaClientes.setAutoCreateRowSorter(
                true
        );

        configurarTabla();

        construirInterfaz();

        configurarEventos();

        cargarClientes();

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
                        tablaClientes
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
                        " Clientes registrados "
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
                        "GESTIÓN DE CLIENTES"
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
                        "Registro y administración de clientes del sistema"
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
        // DATOS PRINCIPALES
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.weightx = 1;

        panel.add(
                crearTituloSeccion(
                        "Datos personales"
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
                txtIdCliente
        );

        agregarCampo(
                panel,
                gbc,
                2,
                1,
                "CI:",
                txtCi
        );

        agregarCampo(
                panel,
                gbc,
                0,
                2,
                "Nombres:",
                txtNombres
        );

        agregarCampo(
                panel,
                gbc,
                2,
                2,
                "Apellido paterno:",
                txtApellidoPaterno
        );

        agregarCampo(
                panel,
                gbc,
                0,
                3,
                "Apellido materno:",
                txtApellidoMaterno
        );

        agregarCampo(
                panel,
                gbc,
                2,
                3,
                "Teléfono:",
                txtTelefono
        );

        // =================================================
        // CONTACTO
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;

        JLabel lblContacto =
                crearTituloSeccion(
                        "Información de contacto"
                );

        lblContacto.setBorder(
                new EmptyBorder(
                        12,
                        0,
                        2,
                        0
                )
        );

        panel.add(
                lblContacto,
                gbc
        );

        gbc.gridwidth = 1;

        agregarCampo(
                panel,
                gbc,
                0,
                5,
                "Dirección:",
                txtDireccion
        );

        agregarCampo(
                panel,
                gbc,
                2,
                5,
                "Correo:",
                txtCorreo
        );

        // =================================================
        // ESTADO
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0;

        panel.add(
                crearLabel(
                        "Estado:"
                ),
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(
                chkEstado,
                gbc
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
                btnEliminar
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
    // CONFIGURAR TABLA
    // =====================================================

    private void configurarTabla() {

        tablaClientes.setRowHeight(
                30
        );

        tablaClientes.setFillsViewportHeight(
                true
        );

        tablaClientes.setGridColor(
                new Color(
                        225,
                        228,
                        233
                )
        );

        tablaClientes.setShowHorizontalLines(
                true
        );

        tablaClientes.setShowVerticalLines(
                false
        );

        JTableHeader encabezado =
                tablaClientes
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
        // SEMÁFORO DE ESTADO
        // columna 8
        // =================================================

        tablaClientes
                .getColumnModel()
                .getColumn(8)
                .setCellRenderer(
                        new EstadoClienteRenderer()
                );

        // =================================================
        // CENTRAR COLUMNAS
        // =================================================

        DefaultTableCellRenderer centro =
                new DefaultTableCellRenderer();

        centro.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        int[] columnasCentro = {
                0,
                1,
                5,
                9
        };

        for (
                int columna
                : columnasCentro
        ) {

            tablaClientes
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

        tablaClientes
                .getColumnModel()
                .getColumn(0)
                .setPreferredWidth(
                        45
                );

        tablaClientes
                .getColumnModel()
                .getColumn(1)
                .setPreferredWidth(
                        90
                );

        tablaClientes
                .getColumnModel()
                .getColumn(2)
                .setPreferredWidth(
                        130
                );

        tablaClientes
                .getColumnModel()
                .getColumn(3)
                .setPreferredWidth(
                        120
                );

        tablaClientes
                .getColumnModel()
                .getColumn(4)
                .setPreferredWidth(
                        120
                );

        tablaClientes
                .getColumnModel()
                .getColumn(6)
                .setPreferredWidth(
                        180
                );

        tablaClientes
                .getColumnModel()
                .getColumn(7)
                .setPreferredWidth(
                        170
                );

        tablaClientes
                .getColumnModel()
                .getColumn(8)
                .setPreferredWidth(
                        100
                );
    }

    // =====================================================
    // SEMÁFORO ACTIVO / INACTIVO
    // =====================================================

    private class EstadoClienteRenderer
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
                        table.getSelectionBackground()
                );

                componente.setForeground(
                        table.getSelectionForeground()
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
                e -> prepararNuevo()
        );

        btnGuardar.addActionListener(
                e -> guardarCliente()
        );

        btnActualizar.addActionListener(
                e -> actualizarCliente()
        );

        btnEliminar.addActionListener(
                e -> cambiarEstadoCliente()
        );

        btnBuscar.addActionListener(
                e -> buscarClientePorCi()
        );

        btnLimpiar.addActionListener(
                e -> limpiarFormulario()
        );

        tablaClientes
                .getSelectionModel()
                .addListSelectionListener(
                        e -> {

                            if (!e.getValueIsAdjusting()) {

                                cargarClienteSeleccionado();
                            }
                        }
                );

        tablaClientes.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e
                    ) {

                        if (
                                e.getClickCount() == 2
                        ) {

                            cargarClienteSeleccionado();
                        }
                    }
                }
        );
    }

    // =====================================================
    // PREPARAR NUEVO
    // =====================================================

    private void prepararNuevo() {

        limpiarFormulario();

        txtCi.requestFocus();
    }

    // =====================================================
    // GUARDAR
    // =====================================================

    private void guardarCliente() {

        if (!validarFormulario()) {

            return;
        }

        Cliente cliente =
                obtenerClienteFormulario();

        boolean resultado =
                clienteDAO.insertar(
                        cliente
                );

        if (resultado) {

            auditoriaServicio.registrar(
                    usuarioAutenticado
                            .getIdUsuario(),
                    "REGISTRAR_CLIENTE",
                    "Registró al cliente "
                            + cliente
                                    .getNombres()
                            + " "
                            + cliente
                                    .getApellidoPaterno()
                            + " con CI "
                            + cliente
                                    .getCi()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente registrado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarClientes();

            limpiarFormulario();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el cliente.\n"
                            + "Verifique que el CI "
                            + "no esté duplicado.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // ACTUALIZAR
    // =====================================================

    private void actualizarCliente() {

        if (
                txtIdCliente
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un cliente "
                            + "de la tabla.",
                    "Cliente no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!validarFormulario()) {

            return;
        }

        Cliente cliente =
                obtenerClienteFormulario();

        cliente.setIdCliente(
                Integer.parseInt(
                        txtIdCliente
                                .getText()
                                .trim()
                )
        );

        Cliente clienteActual =
                clienteDAO.buscarPorId(
                        cliente.getIdCliente()
                );

        if (clienteActual == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "El cliente ya no existe.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            cargarClientes();

            limpiarFormulario();

            return;
        }

        cliente.setFechaRegistro(
                clienteActual
                        .getFechaRegistro()
        );

        boolean intentaInactivar =
                clienteActual.isEstado()
                && !cliente.isEstado();

        if (
                intentaInactivar
                && clienteDAO
                        .tienePrestamosPendientes(
                                cliente.getIdCliente()
                        )
        ) {

            int pendientes =
                    clienteDAO
                            .contarPrestamosPendientes(
                                    cliente.getIdCliente()
                            );

            JOptionPane.showMessageDialog(
                    this,
                    "No se puede inactivar este cliente.\n\n"
                            + "Tiene "
                            + pendientes
                            + " préstamo(s) ACTIVO(S) o VENCIDO(S) "
                            + "con saldo pendiente.\n\n"
                            + "Primero debe cancelar todas sus "
                            + "obligaciones pendientes.",
                    "Cliente con obligaciones pendientes",
                    JOptionPane.WARNING_MESSAGE
            );

            chkEstado.setSelected(true);

            return;
        }

        boolean resultado =
                clienteDAO.actualizar(
                        cliente
                );

        if (resultado) {

            auditoriaServicio.registrar(
                    usuarioAutenticado
                            .getIdUsuario(),
                    "ACTUALIZAR_CLIENTE",
                    "Actualizó los datos "
                            + "del cliente con CI "
                            + cliente.getCi()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente actualizado correctamente.",
                    "Actualización exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarClientes();

            limpiarFormulario();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo actualizar "
                            + "el cliente.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // ACTIVAR / INACTIVAR
    // =====================================================

    private void cambiarEstadoCliente() {

        if (
                txtIdCliente
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un cliente "
                            + "de la tabla.",
                    "Cliente no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int idCliente =
                Integer.parseInt(
                        txtIdCliente
                                .getText()
                                .trim()
                );

        Cliente cliente =
                clienteDAO.buscarPorId(
                        idCliente
                );

        if (cliente == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "El cliente ya no existe.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            cargarClientes();

            limpiarFormulario();

            return;
        }

        boolean nuevoEstado =
                !cliente.isEstado();

        String accion =
                nuevoEstado
                        ? "activar"
                        : "inactivar";

        if (
                !nuevoEstado
                && clienteDAO
                        .tienePrestamosPendientes(
                                idCliente
                        )
        ) {

            int pendientes =
                    clienteDAO
                            .contarPrestamosPendientes(
                                    idCliente
                            );

            JOptionPane.showMessageDialog(
                    this,
                    "No se puede inactivar este cliente.\n\n"
                            + "Tiene "
                            + pendientes
                            + " préstamo(s) ACTIVO(S) o VENCIDO(S) "
                            + "con saldo pendiente.\n\n"
                            + "Primero debe cancelar todas sus "
                            + "obligaciones pendientes.",
                    "Cliente con obligaciones pendientes",
                    JOptionPane.WARNING_MESSAGE
            );

            chkEstado.setSelected(true);

            return;
        }

        int respuesta =
                JOptionPane.showConfirmDialog(
                        this,
                        "¿Está seguro de "
                                + accion
                                + " al cliente "
                                + cliente
                                        .getNombres()
                                + " "
                                + cliente
                                        .getApellidoPaterno()
                                + "?",
                        "Confirmar cambio de estado",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                respuesta
                        != JOptionPane.YES_OPTION
        ) {

            return;
        }

        cliente.setEstado(
                nuevoEstado
        );

        boolean resultado =
                clienteDAO.actualizar(
                        cliente
                );

        if (resultado) {

            auditoriaServicio.registrar(
                    usuarioAutenticado
                            .getIdUsuario(),

                    nuevoEstado
                            ? "ACTIVAR_CLIENTE"
                            : "INACTIVAR_CLIENTE",

                    (
                            nuevoEstado
                                    ? "Activó"
                                    : "Inactivó"
                    )
                            + " al cliente "
                            + cliente
                                    .getNombres()
                            + " "
                            + cliente
                                    .getApellidoPaterno()
                            + " con CI "
                            + cliente
                                    .getCi()
            );

            JOptionPane.showMessageDialog(
                    this,
                    nuevoEstado
                            ? "Cliente activado correctamente."
                            : "Cliente inactivado correctamente.",
                    "Estado actualizado",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarClientes();

            limpiarFormulario();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo cambiar "
                            + "el estado del cliente.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // BUSCAR
    // =====================================================

    private void buscarClientePorCi() {

        String ci =
                JOptionPane.showInputDialog(
                        this,
                        "Ingrese el CI del cliente:",
                        "Buscar cliente",
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                ci == null
                || ci.isBlank()
        ) {

            return;
        }

        for (
                Cliente cliente
                : clienteDAO.listar()
        ) {

            if (
                    cliente
                            .getCi()
                            .equalsIgnoreCase(
                                    ci.trim()
                            )
            ) {

                cargarClienteEnFormulario(
                        cliente
                );

                seleccionarFila(
                        cliente.getIdCliente()
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "No se encontró un cliente "
                        + "con ese CI.",
                "Sin resultados",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =====================================================
    // VALIDAR
    // =====================================================

    private boolean validarFormulario() {

        if (
                txtCi
                        .getText()
                        .isBlank()
                || txtNombres
                        .getText()
                        .isBlank()
                || txtApellidoPaterno
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "CI, nombres y apellido paterno "
                            + "son obligatorios.",
                    "Campos obligatorios",
                    JOptionPane.WARNING_MESSAGE
            );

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
    // OBTENER CLIENTE
    // =====================================================

    private Cliente obtenerClienteFormulario() {

        Cliente cliente =
                new Cliente();

        cliente.setCi(
                txtCi
                        .getText()
                        .trim()
        );

        cliente.setNombres(
                txtNombres
                        .getText()
                        .trim()
        );

        cliente.setApellidoPaterno(
                txtApellidoPaterno
                        .getText()
                        .trim()
        );

        cliente.setApellidoMaterno(
                convertirVacioEnNull(
                        txtApellidoMaterno
                                .getText()
                )
        );

        cliente.setTelefono(
                convertirVacioEnNull(
                        txtTelefono
                                .getText()
                )
        );

        cliente.setDireccion(
                convertirVacioEnNull(
                        txtDireccion
                                .getText()
                )
        );

        cliente.setCorreo(
                convertirVacioEnNull(
                        txtCorreo
                                .getText()
                )
        );

        cliente.setEstado(
                chkEstado
                        .isSelected()
        );

        cliente.setFechaRegistro(
                LocalDate.now()
        );

        return cliente;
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
    // CARGAR CLIENTES
    // ÚLTIMO → PRIMERO
    // =====================================================

    private void cargarClientes() {

        modeloTabla.setRowCount(
                0
        );

        List<Cliente> clientes =
                clienteDAO.listar();

        for (
                int i = clientes.size() - 1;
                i >= 0;
                i--
        ) {

            Cliente cliente =
                    clientes.get(i);

            modeloTabla.addRow(
                    new Object[]{
                            cliente.getIdCliente(),

                            cliente.getCi(),

                            cliente.getNombres(),

                            cliente.getApellidoPaterno(),

                            cliente.getApellidoMaterno(),

                            cliente.getTelefono(),

                            cliente.getDireccion(),

                            cliente.getCorreo(),

                            cliente.isEstado()
                                    ? "ACTIVO"
                                    : "INACTIVO",

                            cliente.getFechaRegistro()
                    }
            );
        }
    }

    // =====================================================
    // CLIENTE SELECCIONADO
    // =====================================================

    private void cargarClienteSeleccionado() {

        int filaVista =
                tablaClientes
                        .getSelectedRow();

        if (filaVista < 0) {

            actualizarEstadoBotones();

            return;
        }

        int filaModelo =
                tablaClientes
                        .convertRowIndexToModel(
                                filaVista
                        );

        int idCliente =
                Integer.parseInt(
                        modeloTabla
                                .getValueAt(
                                        filaModelo,
                                        0
                                )
                                .toString()
                );

        Cliente cliente =
                clienteDAO.buscarPorId(
                        idCliente
                );

        if (cliente != null) {

            cargarClienteEnFormulario(
                    cliente
            );
        }
    }

    // =====================================================
    // CARGAR CLIENTE EN FORMULARIO
    // =====================================================

    private void cargarClienteEnFormulario(
            Cliente cliente
    ) {

        txtIdCliente.setText(
                String.valueOf(
                        cliente.getIdCliente()
                )
        );

        txtCi.setText(
                valorSeguro(
                        cliente.getCi()
                )
        );

        txtNombres.setText(
                valorSeguro(
                        cliente.getNombres()
                )
        );

        txtApellidoPaterno.setText(
                valorSeguro(
                        cliente.getApellidoPaterno()
                )
        );

        txtApellidoMaterno.setText(
                valorSeguro(
                        cliente.getApellidoMaterno()
                )
        );

        txtTelefono.setText(
                valorSeguro(
                        cliente.getTelefono()
                )
        );

        txtDireccion.setText(
                valorSeguro(
                        cliente.getDireccion()
                )
        );

        txtCorreo.setText(
                valorSeguro(
                        cliente.getCorreo()
                )
        );

        chkEstado.setSelected(
                cliente.isEstado()
        );

        actualizarEstadoBotones();
    }

    // =====================================================
    // SELECCIONAR FILA
    // =====================================================

    private void seleccionarFila(
            int idCliente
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
                    idTabla == idCliente
            ) {

                int filaVista =
                        tablaClientes
                                .convertRowIndexToView(
                                        fila
                                );

                tablaClientes
                        .setRowSelectionInterval(
                                filaVista,
                                filaVista
                        );

                tablaClientes
                        .scrollRectToVisible(
                                tablaClientes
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

        txtIdCliente.setText("");

        txtCi.setText("");

        txtNombres.setText("");

        txtApellidoPaterno.setText("");

        txtApellidoMaterno.setText("");

        txtTelefono.setText("");

        txtDireccion.setText("");

        txtCorreo.setText("");

        chkEstado.setSelected(
                true
        );

        tablaClientes.clearSelection();

        actualizarEstadoBotones();

        txtCi.requestFocus();
    }

    // =====================================================
    // ESTADO BOTONES
    // =====================================================

    private void actualizarEstadoBotones() {

        boolean clienteSeleccionado =
                !txtIdCliente
                        .getText()
                        .isBlank();

        btnActualizar.setEnabled(
                clienteSeleccionado
        );

        btnEliminar.setEnabled(
                clienteSeleccionado
        );

        btnGuardar.setEnabled(
                !clienteSeleccionado
        );
    }
}