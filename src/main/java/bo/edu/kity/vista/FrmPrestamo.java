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
import java.io.File;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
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
import bo.edu.kity.dao.GarantiaDAO;
import bo.edu.kity.dao.PrestamoDAO;
import bo.edu.kity.dao.UsuarioDAO;
import bo.edu.kity.modelo.Cliente;
import bo.edu.kity.modelo.Garantia;
import bo.edu.kity.modelo.ItemCombo;
import bo.edu.kity.modelo.Prestamo;
import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.reporte.GeneradorContrato;
import bo.edu.kity.servicio.PrestamoServicio;
import bo.edu.kity.util.EstiloUI;

public class FrmPrestamo extends JInternalFrame {

    // =====================================================
    // COLORES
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

    private static final Color VERDE_FONDO =
            new Color(198, 239, 206);

    private static final Color VERDE_TEXTO =
            new Color(0, 97, 0);

    private static final Color AMARILLO_FONDO =
            new Color(255, 235, 156);

    private static final Color AMARILLO_TEXTO =
            new Color(156, 101, 0);

    private static final Color ROJO_FONDO =
            new Color(255, 199, 206);

    private static final Color ROJO_TEXTO =
            new Color(156, 0, 6);

    // =====================================================
    // CAMPOS
    // =====================================================

    private final JTextField txtIdPrestamo;
    private final JTextField txtCodigoPrestamo;
    private final JTextField txtMontoPrestamo;
    private final JTextField txtTasaInteres;
    private final JTextField txtPlazo;
    private final JTextField txtFechaPrestamo;
    private final JTextField txtFechaVencimiento;
    private final JTextField txtSaldoPendiente;
    private final JTextField txtObservaciones;

    private final JComboBox<ItemCombo> cmbCliente;
    private final JComboBox<ItemCombo> cmbUsuario;
    private final JComboBox<ItemCombo> cmbGarantia;

    private final JComboBox<String> cmbEstado;

    // =====================================================
    // BOTONES
    // =====================================================

    private final JButton btnNuevo;
    private final JButton btnGuardar;
    private final JButton btnActualizar;
    private final JButton btnAnular;
    private final JButton btnRematar;
   
    private final JButton btnBuscar;
    private final JButton btnCalcular;
    private final JButton btnLimpiar;

    // =====================================================
    // TABLA
    // =====================================================

    private final JTable tablaPrestamos;

    private final DefaultTableModel modeloTabla;

    // =====================================================
    // DAO Y SERVICIOS
    // =====================================================

    private final PrestamoDAO prestamoDAO;
    private final ClienteDAO clienteDAO;
    private final UsuarioDAO usuarioDAO;
    private final GarantiaDAO garantiaDAO;

    private final PrestamoServicio prestamoServicio;

    private final GeneradorContrato generadorContrato;

    private final Usuario usuarioAutenticado;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmPrestamo(
            Usuario usuarioAutenticado
    ) {

        super(
                "Gestión de Préstamos",
                true,
                true,
                true,
                true
        );

        this.usuarioAutenticado =
                usuarioAutenticado;

        prestamoDAO =
                new PrestamoDAO();

        clienteDAO =
                new ClienteDAO();

        usuarioDAO =
                new UsuarioDAO();

        garantiaDAO =
                new GarantiaDAO();

        prestamoServicio =
                new PrestamoServicio();

        generadorContrato =
                new GeneradorContrato();

        setSize(
                1100,
                650
        );

        setMinimumSize(
                new Dimension(
                        900,
                        550
                )
        );

        // =================================================
        // CAMPOS
        // =================================================

        txtIdPrestamo =
                new JTextField(18);

        txtCodigoPrestamo =
                new JTextField(18);

        txtMontoPrestamo =
                new JTextField(18);

        txtTasaInteres =
                new JTextField(18);

        txtPlazo =
                new JTextField(18);

        txtFechaPrestamo =
                new JTextField(18);

        txtFechaVencimiento =
                new JTextField(18);

        txtSaldoPendiente =
                new JTextField(18);

        txtObservaciones =
                new JTextField(18);

        txtIdPrestamo.setEditable(false);

        txtCodigoPrestamo.setEditable(false);

        txtFechaVencimiento.setEditable(false);

        aplicarEstiloCampoBloqueado(
                txtIdPrestamo
        );

        aplicarEstiloCampoBloqueado(
                txtCodigoPrestamo
        );

        aplicarEstiloCampoBloqueado(
                txtFechaVencimiento
        );

        // =================================================
        // COMBOS
        // =================================================

        cmbCliente =
                new JComboBox<>();

        cmbUsuario =
                new JComboBox<>();

        cmbGarantia =
                new JComboBox<>();

        cmbEstado =
        new JComboBox<>(
                new String[]{
                        "ACTIVO",
                        "VENCIDO",
                        "CANCELADO",
                        "ANULADO"
                }
        );

        cmbEstado.setRenderer(
                new EstadoComboRenderer()
        );

        // =================================================
        // BOTONES
        // =================================================

        btnNuevo =
                new JButton("Nuevo");

        btnGuardar =
                new JButton("Guardar");

        btnActualizar =
                new JButton("Actualizar");

        btnAnular =
        new JButton("Anular");

        btnRematar = new JButton("Rematar / Vender");
        configurarBoton(btnRematar);
        btnRematar.setPreferredSize(new Dimension(145, 32));
        EstiloUI.botonPeligro(btnRematar);

        btnBuscar =
                new JButton("Buscar");

        btnBuscar.setToolTipText(
                "Buscar préstamo por código PRE-xxx o por nombre del cliente"
        );

        btnCalcular =
                new JButton("Calcular fechas");

        btnLimpiar =
                new JButton("Limpiar");

        configurarBoton(btnNuevo);
        configurarBoton(btnGuardar);
        configurarBoton(btnActualizar);
        configurarBoton(btnAnular);
       
        configurarBoton(btnBuscar);
        configurarBoton(btnCalcular);
        configurarBoton(btnLimpiar);
        EstiloUI.botonNeutro(btnNuevo);
        EstiloUI.botonExito(btnGuardar);
        EstiloUI.botonPrimario(btnActualizar);
        EstiloUI.botonPeligro(btnAnular);
        EstiloUI.botonPrimario(btnBuscar);
        EstiloUI.botonPrimario(btnCalcular);
        EstiloUI.botonNeutro(btnLimpiar);

        // =================================================
        // TABLA
        // =================================================

        modeloTabla =
                new DefaultTableModel(
                        new Object[]{
                                "ID",
                                "Código",
                                "Cliente",
                                "Usuario",
                                "Garantía",
                                "Monto",
                                "Interés",
                                "Plazo",
                                "Fecha préstamo",
                                "Vencimiento",
                                "Saldo",
                                "Estado"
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

        tablaPrestamos =
                new JTable(
                        modeloTabla
                );

        tablaPrestamos.setSelectionMode(
                ListSelectionModel
                        .SINGLE_SELECTION
        );

        tablaPrestamos.setAutoCreateRowSorter(
                true
        );

        configurarTabla();

        construirInterfaz();

        configurarEventos();

        cargarClientes();

        cargarUsuarios();

        cargarGarantias();

        cargarPrestamos();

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
        // CONTENIDO CENTRAL
        // =================================================

        JPanel panelCentro =
                new JPanel(
                        new BorderLayout(
                                10,
                                12
                        )
                );

        panelCentro.setOpaque(false);

        JPanel panelDatos =
                crearPanelDatos();

        JPanel panelBotones =
                crearPanelBotones();

        JPanel panelSuperior =
                new JPanel(
                        new BorderLayout(
                                0,
                                10
                        )
                );

        panelSuperior.setOpaque(false);

        panelSuperior.add(
                panelDatos,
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
                        tablaPrestamos
                );

        scrollTabla.setPreferredSize(
                new Dimension(
                        1000,
                        300
                )
        );

        scrollTabla.setMinimumSize(
                new Dimension(
                        800,
                        250
                )
        );

        scrollTabla.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        " Préstamos registrados "
                )
        );

        scrollTabla.getViewport()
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
        // SCROLL GENERAL DE TODO EL FORMULARIO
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

        scrollGeneral.getViewport()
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

        textos.setOpaque(false);

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor =
                GridBagConstraints.WEST;

        JLabel lblTitulo =
                new JLabel(
                        "GESTIÓN DE PRÉSTAMOS"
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
                        "Registro, control y administración de préstamos"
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
    // PANEL DATOS
    // =====================================================

    private JPanel crearPanelDatos() {

        JPanel contenedor =
                new JPanel(
                        new GridBagLayout()
                );

        contenedor.setBackground(
                COLOR_PANEL
        );

        contenedor.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        new EmptyBorder(
                                12,
                                15,
                                12,
                                15
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        5,
                        8,
                        5,
                        8
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        // =================================================
        // INFORMACIÓN GENERAL
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.weightx = 1;

        contenedor.add(
                crearTituloSeccion(
                        "Información general"
                ),
                gbc
        );

        gbc.gridwidth = 1;

        agregarCampo(
                contenedor,
                gbc,
                0,
                1,
                "ID:",
                txtIdPrestamo
        );

        agregarCampo(
                contenedor,
                gbc,
                2,
                1,
                "Código:",
                txtCodigoPrestamo
        );

        agregarCombo(
                contenedor,
                gbc,
                0,
                2,
                "Cliente:",
                cmbCliente
        );

        agregarCombo(
                contenedor,
                gbc,
                2,
                2,
                "Usuario:",
                cmbUsuario
        );

        agregarCombo(
                contenedor,
                gbc,
                0,
                3,
                "Garantía:",
                cmbGarantia
        );

        gbc.gridx = 2;
        gbc.gridy = 3;
        gbc.weightx = 0;

        JLabel lblEstado =
                new JLabel(
                        "Estado:"
                );

        lblEstado.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        contenedor.add(
                lblEstado,
                gbc
        );

        gbc.gridx = 3;
        gbc.weightx = 1;

        cmbEstado.setPreferredSize(
                new Dimension(
                        190,
                        28
                )
        );

        contenedor.add(
                cmbEstado,
                gbc
        );

        // =================================================
        // DATOS FINANCIEROS
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;

        JLabel lblFinanciero =
                crearTituloSeccion(
                        "Datos del préstamo"
                );

        lblFinanciero.setBorder(
                new EmptyBorder(
                        10,
                        0,
                        2,
                        0
                )
        );

        contenedor.add(
                lblFinanciero,
                gbc
        );

        gbc.gridwidth = 1;

        agregarCampo(
                contenedor,
                gbc,
                0,
                5,
                "Monto (Bs.):",
                txtMontoPrestamo
        );

        agregarCampo(
                contenedor,
                gbc,
                2,
                5,
                "Tasa de interés (%):",
                txtTasaInteres
        );

        agregarCampo(
                contenedor,
                gbc,
                0,
                6,
                "Plazo (meses):",
                txtPlazo
        );

        agregarCampo(
                contenedor,
                gbc,
                2,
                6,
                "Saldo pendiente:",
                txtSaldoPendiente
        );

        agregarCampo(
                contenedor,
                gbc,
                0,
                7,
                "Fecha préstamo:",
                txtFechaPrestamo
        );

        agregarCampo(
                contenedor,
                gbc,
                2,
                7,
                "Vencimiento:",
                txtFechaVencimiento
        );

        agregarCampo(
                contenedor,
                gbc,
                0,
                8,
                "Observaciones:",
                txtObservaciones
        );

        gbc.gridx = 2;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.weightx = 1;

        contenedor.add(
                btnCalcular,
                gbc
        );

        return contenedor;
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
                                5
                        )
                );

        panel.setOpaque(false);

        panel.add(btnNuevo);
        panel.add(btnGuardar);
        panel.add(btnActualizar);
        panel.add(btnAnular);
        panel.add(btnRematar);
        panel.add(btnBuscar);
        panel.add(btnLimpiar);
        return panel;
    }

    // =====================================================
    // TÍTULO SECCIÓN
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

    // =====================================================
    // AGREGAR CAMPO
    // =====================================================

    private void agregarCampo(
            JPanel panel,
            GridBagConstraints gbc,
            int columna,
            int fila,
            String texto,
            JTextField campo
    ) {

        gbc.gridx = columna;
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.weightx = 0;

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

        panel.add(
                label,
                gbc
        );

        gbc.gridx = columna + 1;
        gbc.weightx = 1;

        campo.setPreferredSize(
                new Dimension(
                        190,
                        28
                )
        );

        panel.add(
                campo,
                gbc
        );
    }

    // =====================================================
    // AGREGAR COMBO
    // =====================================================

    private void agregarCombo(
            JPanel panel,
            GridBagConstraints gbc,
            int columna,
            int fila,
            String texto,
            JComboBox<ItemCombo> combo
    ) {

        gbc.gridx = columna;
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.weightx = 0;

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

        panel.add(
                label,
                gbc
        );

        gbc.gridx = columna + 1;
        gbc.weightx = 1;

        combo.setPreferredSize(
                new Dimension(
                        230,
                        28
                )
        );

        panel.add(
                combo,
                gbc
        );
    }

    // =====================================================
    // ESTILO CAMPO BLOQUEADO
    // =====================================================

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

    // =====================================================
    // BOTONES
    // =====================================================

    private void configurarBoton(
            JButton boton
    ) {

        boton.setPreferredSize(
                new Dimension(
                        125,
                        32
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

        // Efecto cebra, encabezado moderno y centrado global
        EstiloUI.estilizarTabla(tablaPrestamos, 11);

        // Si quieres conservar el semáforo con fondo de color en la columna Estado:
        tablaPrestamos
                .getColumnModel()
                .getColumn(11)
                .setCellRenderer(new EstadoPrestamoRenderer());

        tablaPrestamos.getColumnModel().getColumn(0).setPreferredWidth(45);
        tablaPrestamos.getColumnModel().getColumn(1).setPreferredWidth(85);
        tablaPrestamos.getColumnModel().getColumn(2).setPreferredWidth(160);
        tablaPrestamos.getColumnModel().getColumn(3).setPreferredWidth(120);
        tablaPrestamos.getColumnModel().getColumn(4).setPreferredWidth(100);
        tablaPrestamos.getColumnModel().getColumn(11).setPreferredWidth(110);
    }

    // =====================================================
    // SEMÁFORO TABLA
    // =====================================================

    private class EstadoPrestamoRenderer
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

                case "VENCIDO":

                    componente.setBackground(
                            AMARILLO_FONDO
                    );

                    componente.setForeground(
                            AMARILLO_TEXTO
                    );

                    break;

                case "CANCELADO":

                    componente.setBackground(
                            ROJO_FONDO
                    );

                    componente.setForeground(
                            ROJO_TEXTO
                    );

                    break;
                    case "ANULADO":

    componente.setBackground(
            new Color(225, 225, 225)
    );

    componente.setForeground(
            new Color(90, 90, 90)
    );

    break;

                default:

                    componente.setBackground(
                            Color.WHITE
                    );

                    componente.setForeground(
                            Color.BLACK
                    );
            }

            return componente;
        }
    }

    // =====================================================
    // SEMÁFORO COMBO
    // =====================================================

    private class EstadoComboRenderer
            extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(
                JList<?> list,
                Object value,
                int index,
                boolean isSelected,
                boolean cellHasFocus
        ) {

            JLabel label =
                    (JLabel)
                            super
                                    .getListCellRendererComponent(
                                            list,
                                            value,
                                            index,
                                            isSelected,
                                            cellHasFocus
                                    );

            String estado =
                    value == null
                            ? ""
                            : value
                                    .toString()
                                    .toUpperCase();

            label.setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            label.setFont(
                    label
                            .getFont()
                            .deriveFont(
                                    Font.BOLD
                            )
            );

            switch (estado) {

                case "ACTIVO":

                    label.setText(
                            "●  ACTIVO"
                    );

                    if (!isSelected) {

                        label.setBackground(
                                VERDE_FONDO
                        );

                        label.setForeground(
                                VERDE_TEXTO
                        );
                    }

                    break;

                case "VENCIDO":

                    label.setText(
                            "●  VENCIDO"
                    );

                    if (!isSelected) {

                        label.setBackground(
                                AMARILLO_FONDO
                        );

                        label.setForeground(
                                AMARILLO_TEXTO
                        );
                    }

                    break;

                case "CANCELADO":

                    label.setText(
                            "●  CANCELADO"
                    );

                    if (!isSelected) {

                        label.setBackground(
                                ROJO_FONDO
                        );

                        label.setForeground(
                                ROJO_TEXTO
                        );
                    }

                    break;
                    case "ANULADO":

    label.setText(
            "●  ANULADO"
    );

    if (!isSelected) {

        label.setBackground(
                new Color(225, 225, 225)
        );

        label.setForeground(
                new Color(90, 90, 90)
        );
    }

    break;

                default:

                    label.setText(
                            estado
                    );
            }

            return label;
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
            e -> guardarPrestamo()
    );

    btnActualizar.addActionListener(
            e -> actualizarPrestamo()
    );
    btnAnular.addActionListener(
        e -> anularPrestamo()
);
       btnRematar.addActionListener(e -> rematarPrestamo());

    btnBuscar.addActionListener(
            e -> buscarPrestamoPorCodigo()
    );

    btnCalcular.addActionListener(
            e -> calcularFechas()
    );

    btnLimpiar.addActionListener(
            e -> limpiarFormulario()
    );

    // =================================================
    // CAMBIO DE CLIENTE
    // RECARGAR GARANTÍAS DEL CLIENTE SELECCIONADO
    // SOLO CUANDO ES PRÉSTAMO NUEVO
    // =================================================

    cmbCliente.addActionListener(
            e -> {

                if (txtIdPrestamo.getText().isBlank()) {

                    cargarGarantias();
                }
            }
    );

    tablaPrestamos
            .getSelectionModel()
            .addListSelectionListener(
                    e -> {

                        if (!e.getValueIsAdjusting()) {

                            cargarPrestamoSeleccionado();
                        }
                    }
            );
}

    // =====================================================
    // CLIENTES
    // =====================================================

    private void cargarClientes() {

        int idSeleccionado =
                obtenerIdCombo(
                        cmbCliente
                );

        cmbCliente.removeAllItems();

        java.util.List<Cliente> clientes =
                clienteDAO.listar();

        // Último cliente registrado -> primero
        for (
                int i = clientes.size() - 1;
                i >= 0;
                i--
        ) {

            Cliente cliente =
                    clientes.get(i);

            if (cliente.isEstado()) {

                cmbCliente.addItem(
                        new ItemCombo(
                                cliente.getIdCliente(),
                                cliente.getCi()
                                        + " - "
                                        + cliente
                                                .obtenerNombreCompleto()
                        )
                );
            }
        }

        if (idSeleccionado > 0) {

            seleccionarItem(
                    cmbCliente,
                    idSeleccionado
            );
        }

        if (
                cmbCliente.getSelectedIndex() < 0
                && cmbCliente.getItemCount() > 0
        ) {

            cmbCliente.setSelectedIndex(
                    0
            );
        }
    }

    // =====================================================
    // USUARIOS
    // =====================================================

    private void cargarUsuarios() {

        cmbUsuario.removeAllItems();

        for (
                Usuario usuario
                : usuarioDAO.listar()
        ) {

            if (usuario.isEstado()) {

                cmbUsuario.addItem(
                        new ItemCombo(
                                usuario.getIdUsuario(),
                                usuario.getUsuario()
                                        + " - "
                                        + usuario
                                                .obtenerNombreCompleto()
                        )
                );
            }
        }
    }

    // =====================================================
    // GARANTÍAS
    // =====================================================

    private void cargarGarantias() {

    // =================================================
    // OBTENER CLIENTE SELECCIONADO
    // =================================================

    int idClienteSeleccionado =
            obtenerIdCombo(
                    cmbCliente
            );

    // =================================================
    // CONSERVAR GARANTÍA CUANDO EDITAMOS
    // =================================================

    int idGarantiaPrestamoActual =
            0;

    if (
            !txtIdPrestamo
                    .getText()
                    .isBlank()
    ) {

        try {

            int idPrestamo =
                    Integer.parseInt(
                            txtIdPrestamo
                                    .getText()
                                    .trim()
                    );

            Prestamo prestamoActual =
                    prestamoDAO.buscarPorId(
                            idPrestamo
                    );

            if (
                    prestamoActual
                            != null
            ) {

                idGarantiaPrestamoActual =
                        prestamoActual
                                .getIdGarantia();

                idClienteSeleccionado =
                        prestamoActual
                                .getIdCliente();
            }

        } catch (Exception e) {

            idGarantiaPrestamoActual =
                    0;
        }
    }

    cmbGarantia.removeAllItems();

    // =================================================
    // SIN CLIENTE SELECCIONADO
    // =================================================

    if (
            idClienteSeleccionado
                    <= 0
    ) {

        return;
    }

    // =================================================
    // PRÉSTAMO NUEVO
    // SOLO GARANTÍAS DISPONIBLES DEL CLIENTE
    // =================================================

    if (
            txtIdPrestamo
                    .getText()
                    .isBlank()
    ) {

        java.util.List<Garantia> garantias =
                garantiaDAO
                        .listarDisponiblesPorCliente(
                                idClienteSeleccionado
                        );

        for (
                Garantia garantia
                : garantias
        ) {

            cmbGarantia.addItem(
                    new ItemCombo(
                            garantia.getIdGarantia(),
                            garantia.getCodigoGarantia()
                                    + " - "
                                    + garantia.getDescripcion()
                    )
            );
        }

        if (
                cmbGarantia.getItemCount()
                        > 0
        ) {

            cmbGarantia.setSelectedIndex(
                    0
            );
        }

        return;
    }

    // =================================================
    // PRÉSTAMO EXISTENTE
    //
    // MOSTRAR:
    // 1. GARANTÍAS DISPONIBLES DEL MISMO CLIENTE
    // 2. GARANTÍA ACTUAL DEL PRÉSTAMO
    //    AUNQUE ESTÉ EMPEÑADA / LIBERADA
    // =================================================

    java.util.List<Garantia> garantiasCliente =
            garantiaDAO.listarPorCliente(
                    idClienteSeleccionado
            );

    for (
            Garantia garantia
            : garantiasCliente
    ) {

        boolean disponible =
                "DISPONIBLE"
                        .equalsIgnoreCase(
                                garantia.getEstado()
                        );

        boolean esGarantiaActual =
                garantia.getIdGarantia()
                        == idGarantiaPrestamoActual;

        if (
                disponible
                || esGarantiaActual
        ) {

            cmbGarantia.addItem(
                    new ItemCombo(
                            garantia.getIdGarantia(),
                            garantia.getCodigoGarantia()
                                    + " - "
                                    + garantia.getDescripcion()
                                    + (
                                            esGarantiaActual
                                                    && !disponible
                                                    ? " ["
                                                    + garantia.getEstado()
                                                    + "]"
                                                    : ""
                                    )
                    )
            );
        }
    }

    if (
            idGarantiaPrestamoActual
                    > 0
    ) {

        seleccionarItem(
                cmbGarantia,
                idGarantiaPrestamoActual
        );
    }
}
    // =====================================================
    // GUARDAR
    // =====================================================

    private void guardarPrestamo() {

        if (!validarFormulario()) {

            return;
        }

        Prestamo prestamo =
                obtenerPrestamoFormulario();

        boolean resultado =
                prestamoServicio
                        .registrarPrestamo(
                                prestamo,
                                usuarioAutenticado
                                        .getIdUsuario()
                        );

        if (resultado) {

            boolean contratoGenerado =
                    generarContratoPrestamo(
                            prestamo
                    );

            if (contratoGenerado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Préstamo registrado correctamente.\n"
                                + "Contrato generado correctamente.",
                        "Registro exitoso",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Préstamo registrado correctamente,\n"
                                + "pero no se pudo generar "
                                + "el contrato PDF.",
                        "Contrato no generado",
                        JOptionPane.WARNING_MESSAGE
                );
            }

            limpiarFormulario();

            cargarClientes();

            cargarGarantias();

            cargarPrestamos();

        }else{
            String detalle = prestamoServicio.getUltimoError();
            if (detalle != null && !detalle.isBlank()) {
                JOptionPane.showMessageDialog(
                        this,
                        detalle,
                        "Validación de garantía",
                        JOptionPane.WARNING_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo registrar el préstamo.\n"
                                + "Verifique que el código "
                                + "no esté duplicado y que "
                                + "la garantía continúe disponible.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // =====================================================
    // ACTUALIZAR
    // =====================================================

    private void actualizarPrestamo() {
        if (txtIdPrestamo.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Seleccione un préstamo de la tabla.",
                    "Préstamo no seleccionado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarFormulario()) return;

        int idPrestamo = Integer.parseInt(txtIdPrestamo.getText().trim());
        Prestamo actual = prestamoDAO.buscarPorId(idPrestamo);

        if (actual == null) {
            JOptionPane.showMessageDialog(this, "El préstamo ya no existe.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            cargarPrestamos();
            limpiarFormulario();
            return;
        }

        boolean tieneMovimientos =
                prestamoDAO.tieneMovimientosFinancieros(idPrestamo);

        Prestamo prestamo = obtenerPrestamoFormulario();
        prestamo.setIdPrestamo(idPrestamo);
        prestamo.setFechaRegistro(actual.getFechaRegistro());

        if (tieneMovimientos) {
            boolean cambioFinanciero =
                    Double.compare(prestamo.getMontoPrestamo(), actual.getMontoPrestamo()) != 0
                    || Double.compare(prestamo.getTasaInteres(), actual.getTasaInteres()) != 0
                    || prestamo.getPlazo() != actual.getPlazo()
                    || !prestamo.getFechaPrestamo().equals(actual.getFechaPrestamo())
                    || !prestamo.getFechaVencimiento().equals(actual.getFechaVencimiento())
                    || Double.compare(prestamo.getSaldoPendiente(), actual.getSaldoPendiente()) != 0
                    || prestamo.getIdCliente() != actual.getIdCliente()
                    || prestamo.getIdGarantia() != actual.getIdGarantia()
                    || !prestamo.getEstado().equalsIgnoreCase(actual.getEstado());

            if (cambioFinanciero) {
                JOptionPane.showMessageDialog(
                        this,
                        "Este préstamo ya tiene pagos o renovaciones.\n\n"
                        + "Sus datos financieros están protegidos.\n"
                        + "Los cambios de saldo e interés deben realizarse "
                        + "desde Pagos o Renovaciones.\n\n"
                        + "Solo puede actualizar datos no financieros, "
                        + "como las observaciones.",
                        "Préstamo protegido",
                        JOptionPane.WARNING_MESSAGE);
                cargarPrestamoEnFormulario(actual);
                return;
            }
            prestamo.setInteresPendiente(actual.getInteresPendiente());
        } else {
            double interes = PrestamoServicio.calcularInteres(
                    prestamo.getSaldoPendiente(),
                    prestamo.getTasaInteres()
            );
            prestamo.setInteresPendiente(interes);
        }

        if (prestamoDAO.actualizar(prestamo)) {
            String mensaje;
            if (tieneMovimientos) {
                mensaje = "Préstamo actualizado correctamente.\n"
                        + "Los valores financieros fueron protegidos.";
            } else {
                double total = PrestamoServicio.redondear(
                        prestamo.getSaldoPendiente()
                                + prestamo.getInteresPendiente());
                mensaje = "Préstamo actualizado correctamente.\n\n"
                        + "Interés pendiente recalculado: Bs. "
                        + prestamo.getInteresPendiente()
                        + "\nTotal pendiente: Bs. " + total;
            }


            JOptionPane.showMessageDialog(this, mensaje,
                    "Actualización exitosa", JOptionPane.INFORMATION_MESSAGE);
            cargarPrestamos();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el préstamo.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

   // =====================================================
// ANULAR PRÉSTAMO
// =====================================================

private void anularPrestamo() {

    // =============================================
    // 1. VERIFICAR SELECCIÓN
    // =============================================

    if (txtIdPrestamo.getText().isBlank()) {

        JOptionPane.showMessageDialog(
                this,
                "Seleccione el préstamo que desea anular.",
                "Préstamo no seleccionado",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    int idPrestamo;

    try {

        idPrestamo =
                Integer.parseInt(
                        txtIdPrestamo
                                .getText()
                                .trim()
                );

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "El identificador del préstamo no es válido.",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );

        return;
    }

    // =============================================
    // 2. OBTENER PRÉSTAMO ACTUAL
    // =============================================

    Prestamo prestamo =
            prestamoDAO.buscarPorId(
                    idPrestamo
            );

    if (prestamo == null) {

        JOptionPane.showMessageDialog(
                this,
                "El préstamo seleccionado ya no existe.",
                "Préstamo no encontrado",
                JOptionPane.ERROR_MESSAGE
        );

        cargarPrestamos();
        limpiarFormulario();

        return;
    }

    // =============================================
    // 3. VALIDAR ESTADO
    // =============================================

    if (!"ACTIVO".equalsIgnoreCase(
                prestamo.getEstado()
            )
            && !"VENCIDO".equalsIgnoreCase(
                prestamo.getEstado()
            )) {

        JOptionPane.showMessageDialog(
                this,
                "El préstamo "
                        + prestamo.getCodigoPrestamo()
                        + " no puede anularse porque su estado es "
                        + prestamo.getEstado()
                        + ".",
                "Anulación no permitida",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    // =============================================
    // 4. VALIDAR PAGOS
    // =============================================

    if (prestamoDAO.tienePagos(
            idPrestamo
    )) {

        JOptionPane.showMessageDialog(
                this,
                "El préstamo "
                        + prestamo.getCodigoPrestamo()
                        + " tiene pagos registrados.\n\n"
                        + "Por seguridad financiera no puede anularse.",
                "Préstamo con pagos",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    // =============================================
    // 5. VALIDAR RENOVACIONES
    // =============================================

    if (prestamoDAO.tieneRenovaciones(
            idPrestamo
    )) {

        JOptionPane.showMessageDialog(
                this,
                "El préstamo "
                        + prestamo.getCodigoPrestamo()
                        + " tiene renovaciones registradas.\n\n"
                        + "Por seguridad no puede anularse.",
                "Préstamo con renovaciones",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    // =============================================
    // 6. SOLICITAR MOTIVO
    // =============================================

    String motivo =
            JOptionPane.showInputDialog(
                    this,
                    "Ingrese el motivo de la anulación de "
                            + prestamo.getCodigoPrestamo()
                            + ":",
                    "Motivo de anulación",
                    JOptionPane.QUESTION_MESSAGE
            );

    if (motivo == null) {
        return;
    }

    motivo = motivo.trim();

    if (motivo.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Debe ingresar un motivo para anular el préstamo.",
                "Motivo obligatorio",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    if (motivo.length() > 255) {

        JOptionPane.showMessageDialog(
                this,
                "El motivo no puede superar los 255 caracteres.",
                "Motivo demasiado largo",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    // =============================================
    // 7. CONFIRMACIÓN FINAL
    // =============================================

    int confirmacion =
            JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro de anular el préstamo?\n\n"
                            + "Código: "
                            + prestamo.getCodigoPrestamo()
                            + "\n"
                            + "Monto: Bs. "
                            + PrestamoServicio.redondear(prestamo.getMontoPrestamo())
                            + "\n"
                            + "Garantía: "
                            + obtenerCodigoGarantia(
                                    prestamo.getIdGarantia()
                            )
                            + "\n"
                            + "Motivo: "
                            + motivo
                            + "\n\n"
                            + "El préstamo quedará como ANULADO\n"
                            + "y la garantía volverá a DISPONIBLE.",
                    "Confirmar anulación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

    if (confirmacion
            != JOptionPane.YES_OPTION) {

        return;
    }

    // =============================================
    // 8. ANULAR
    // =============================================

    boolean resultado =
            prestamoServicio.anularPrestamo(
                    idPrestamo,
                    motivo,
                    usuarioAutenticado
                            .getIdUsuario()
            );

    // =============================================
    // 9. RESULTADO
    // =============================================

    if (resultado) {

        JOptionPane.showMessageDialog(
                this,
                "Préstamo "
                        + prestamo.getCodigoPrestamo()
                        + " anulado correctamente.\n\n"
                        + "La garantía "
                        + obtenerCodigoGarantia(
                                prestamo.getIdGarantia()
                        )
                        + " volvió a estar DISPONIBLE.",
                "Préstamo anulado",
                JOptionPane.INFORMATION_MESSAGE
        );

        cargarClientes();
        cargarGarantias();
        cargarPrestamos();
        limpiarFormulario();

    } else {

        JOptionPane.showMessageDialog(
                this,
                "No se pudo anular el préstamo.\n\n"
                        + "Verifique que continúe ACTIVO o VENCIDO\n"
                        + "y que no tenga pagos ni renovaciones.",
                "Anulación no realizada",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
    
    // =====================================================
    // BUSCAR
    // =====================================================

    private void buscarPrestamoPorCodigo() {

        String criterio =
                JOptionPane.showInputDialog(
                        this,
                        "Ingrese el código del préstamo "
                                + "(por ejemplo PRE-0020)\n"
                                + "o el nombre/apellido del cliente:",
                        "Buscar préstamo",
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                criterio == null
                || criterio.isBlank()
        ) {

            return;
        }

        criterio =
                criterio.trim();

        java.util.List<Prestamo> coincidencias =
                new java.util.ArrayList<>();

        Prestamo coincidenciaCodigoExacto =
                null;

        for (
                Prestamo prestamo
                : prestamoDAO.listar()
        ) {

            String codigoPrestamo =
                    prestamo.getCodigoPrestamo() == null
                            ? ""
                            : prestamo
                                    .getCodigoPrestamo()
                                    .trim();

            String nombreCliente =
                    obtenerNombreCliente(
                            prestamo.getIdCliente()
                    );

            if (nombreCliente == null) {

                nombreCliente =
                        "";
            }

            // =================================================
            // PRIORIDAD: CÓDIGO EXACTO
            // =================================================

            if (
                    codigoPrestamo
                            .equalsIgnoreCase(
                                    criterio
                            )
            ) {

                coincidenciaCodigoExacto =
                        prestamo;

                break;
            }

            // =================================================
            // BÚSQUEDA PARCIAL
            // CÓDIGO O NOMBRE/APELLIDO DEL CLIENTE
            // =================================================

            boolean coincideCodigo =
                    codigoPrestamo
                            .toLowerCase()
                            .contains(
                                    criterio.toLowerCase()
                            );

            boolean coincideCliente =
                    nombreCliente
                            .toLowerCase()
                            .contains(
                                    criterio.toLowerCase()
                            );

            if (
                    coincideCodigo
                    || coincideCliente
            ) {

                coincidencias.add(
                        prestamo
                );
            }
        }

        // =================================================
        // SI EL CÓDIGO ES EXACTO, ABRIR DIRECTAMENTE
        // =================================================

        if (
                coincidenciaCodigoExacto
                        != null
        ) {

            cargarPrestamoEnFormulario(
                    coincidenciaCodigoExacto
            );

            seleccionarFila(
                    coincidenciaCodigoExacto
                            .getIdPrestamo()
            );

            return;
        }

        // =================================================
        // SIN RESULTADOS
        // =================================================

        if (
                coincidencias.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se encontraron préstamos "
                            + "que coincidan con:\n"
                            + criterio
                            + "\n\nPuede buscar por código "
                            + "PRE-xxx, nombre o apellido.",
                    "Sin resultados",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        // =================================================
        // UNA SOLA COINCIDENCIA
        // =================================================

        if (
                coincidencias.size()
                        == 1
        ) {

            Prestamo prestamo =
                    coincidencias.get(
                            0
                    );

            cargarPrestamoEnFormulario(
                    prestamo
            );

            seleccionarFila(
                    prestamo.getIdPrestamo()
            );

            return;
        }

        // =================================================
        // VARIAS COINCIDENCIAS
        // PERMITIR AL USUARIO ELEGIR
        // =================================================

        String[] opciones =
                new String[
                        coincidencias.size()
                ];

        for (
                int i = 0;
                i < coincidencias.size();
                i++
        ) {

            Prestamo prestamo =
                    coincidencias.get(
                            i
                    );

            String nombreCliente =
                    obtenerNombreCliente(
                            prestamo.getIdCliente()
                    );

            opciones[i] =
                    prestamo.getCodigoPrestamo()
                            + "  |  "
                            + nombreCliente
                            + "  |  "
                            + prestamo.getEstado()
                            + "  |  Saldo Bs. "
                            + PrestamoServicio.redondear(prestamo.getSaldoPendiente());
        }

        Object seleccion =
                JOptionPane.showInputDialog(
                        this,
                        "Se encontraron "
                                + coincidencias.size()
                                + " préstamos.\n"
                                + "Seleccione el préstamo "
                                + "que desea consultar:",
                        "Resultados de búsqueda",
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        opciones,
                        opciones[0]
                );

        if (
                seleccion == null
        ) {

            return;
        }

        String opcionSeleccionada =
                seleccion.toString();

        for (
                int i = 0;
                i < opciones.length;
                i++
        ) {

            if (
                    opciones[i]
                            .equals(
                                    opcionSeleccionada
                            )
            ) {

                Prestamo prestamo =
                        coincidencias.get(
                                i
                        );

                cargarPrestamoEnFormulario(
                        prestamo
                );

                seleccionarFila(
                        prestamo
                                .getIdPrestamo()
                );

                return;
            }
        }
    }

    // =====================================================
    // CALCULAR FECHAS
    // =====================================================

    private void calcularFechas() {

        try {

            int plazo =
                    Integer.parseInt(
                            txtPlazo
                                    .getText()
                                    .trim()
                    );

            LocalDate fechaPrestamo =
                    LocalDate.parse(
                            txtFechaPrestamo
                                    .getText()
                                    .trim()
                    );

            LocalDate fechaVencimiento =
                    fechaPrestamo
                            .plusMonths(
                                    plazo
                            );

            txtFechaVencimiento.setText(
                    fechaVencimiento
                            .toString()
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese una fecha válida "
                            + "con formato AAAA-MM-DD "
                            + "y un plazo numérico.",
                    "Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // =====================================================
    // VALIDACIÓN
    // =====================================================

    private boolean validarFormulario() {

        if (
                txtCodigoPrestamo
                        .getText()
                        .isBlank()
                || txtMontoPrestamo
                        .getText()
                        .isBlank()
                || txtTasaInteres
                        .getText()
                        .isBlank()
                || txtPlazo
                        .getText()
                        .isBlank()
                || txtFechaPrestamo
                        .getText()
                        .isBlank()
                || txtFechaVencimiento
                        .getText()
                        .isBlank()
                || txtSaldoPendiente
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Complete todos los "
                            + "campos obligatorios.",
                    "Campos obligatorios",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        if (
                cmbCliente.getSelectedItem()
                        == null
                || cmbUsuario.getSelectedItem()
                        == null
                || cmbGarantia.getSelectedItem()
                        == null
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar cliente, "
                            + "usuario y garantía.",
                    "Selección obligatoria",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        try {

            double monto =
                    Double.parseDouble(
                            txtMontoPrestamo
                                    .getText()
                                    .trim()
                    );

            double tasa =
                    Double.parseDouble(
                            txtTasaInteres
                                    .getText()
                                    .trim()
                    );

            int plazo =
                    Integer.parseInt(
                            txtPlazo
                                    .getText()
                                    .trim()
                    );

            double saldo =
                    Double.parseDouble(
                            txtSaldoPendiente
                                    .getText()
                                    .trim()
                    );

            LocalDate.parse(
                    txtFechaPrestamo
                            .getText()
                            .trim()
            );

            LocalDate.parse(
                    txtFechaVencimiento
                            .getText()
                            .trim()
            );

            if (
                    monto <= 0
                    || tasa < 0
                    || plazo <= 0
                    || saldo < 0
            ) {

                throw new IllegalArgumentException();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Revise los valores "
                            + "numéricos y las fechas.\n"
                            + "Las fechas deben usar "
                            + "AAAA-MM-DD.",
                    "Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        return true;
    }

    // =====================================================
    // OBTENER PRÉSTAMO
    // =====================================================

    private Prestamo obtenerPrestamoFormulario() {

        Prestamo prestamo =
                new Prestamo();

        ItemCombo cliente =
                (ItemCombo)
                        cmbCliente
                                .getSelectedItem();

        ItemCombo usuario =
                (ItemCombo)
                        cmbUsuario
                                .getSelectedItem();

        ItemCombo garantia =
                (ItemCombo)
                        cmbGarantia
                                .getSelectedItem();

        prestamo.setIdCliente(
                cliente.getId()
        );

        prestamo.setIdUsuario(
                usuario.getId()
        );

        prestamo.setIdGarantia(
                garantia.getId()
        );

        prestamo.setCodigoPrestamo(
                txtCodigoPrestamo
                        .getText()
                        .trim()
        );

        prestamo.setMontoPrestamo(
                Double.parseDouble(
                        txtMontoPrestamo
                                .getText()
                                .trim()
                )
        );

        prestamo.setTasaInteres(
                Double.parseDouble(
                        txtTasaInteres
                                .getText()
                                .trim()
                )
        );

        prestamo.setPlazo(
                Integer.parseInt(
                        txtPlazo
                                .getText()
                                .trim()
                )
        );

        prestamo.setFechaPrestamo(
                LocalDate.parse(
                        txtFechaPrestamo
                                .getText()
                                .trim()
                )
        );

        prestamo.setFechaVencimiento(
                LocalDate.parse(
                        txtFechaVencimiento
                                .getText()
                                .trim()
                )
        );

        prestamo.setSaldoPendiente(
                Double.parseDouble(
                        txtSaldoPendiente
                                .getText()
                                .trim()
                )
        );

        prestamo.setObservaciones(
                convertirVacioEnNull(
                        txtObservaciones
                                .getText()
                )
        );

        prestamo.setEstado(
                cmbEstado
                        .getSelectedItem()
                        .toString()
        );

        prestamo.setFechaRegistro(
                LocalDate.now()
        );

        return prestamo;
    }

    // =====================================================
    // CARGAR TABLA
    // =====================================================

   // =====================================================
// CARGAR TABLA
// ÚLTIMO PRÉSTAMO → PRIMERO
// =====================================================

private void cargarPrestamos() {

    int idPrestamoSeleccionado =
            obtenerIdPrestamoSeleccionado();

    modeloTabla.setRowCount(
            0
    );

    // Actualiza automáticamente ACTIVO / VENCIDO
    prestamoDAO.actualizarEstadosPorFecha();

    java.util.List<Prestamo> prestamos =
            prestamoDAO.listar();

    // Último préstamo registrado -> primero
    for (
            int i = prestamos.size() - 1;
            i >= 0;
            i--
    ) {

        Prestamo prestamo =
                prestamos.get(i);

        modeloTabla.addRow(
                new Object[]{
                        prestamo.getIdPrestamo(),

                        prestamo.getCodigoPrestamo(),

                        obtenerNombreCliente(
                                prestamo.getIdCliente()
                        ),

                        obtenerNombreUsuario(
                                prestamo.getIdUsuario()
                        ),

                        obtenerCodigoGarantia(
                                prestamo.getIdGarantia()
                        ),

                        prestamo.getMontoPrestamo(),

                        prestamo.getTasaInteres(),

                        prestamo.getPlazo(),

                        prestamo.getFechaPrestamo(),

                        prestamo.getFechaVencimiento(),

                        prestamo.getSaldoPendiente(),

                        prestamo.getEstado()
                }
        );
    }

    modeloTabla.fireTableDataChanged();

    tablaPrestamos.revalidate();
    tablaPrestamos.repaint();

    if (idPrestamoSeleccionado > 0) {

        seleccionarFila(
                idPrestamoSeleccionado
        );

    } else if (
            tablaPrestamos.getRowCount() > 0
    ) {

        tablaPrestamos.scrollRectToVisible(
                tablaPrestamos.getCellRect(
                        0,
                        0,
                        true
                )
        );
    }
}

    // =====================================================
    // NOMBRE CLIENTE
    // =====================================================

    private String obtenerNombreCliente(
            int idCliente
    ) {

        for (
                Cliente cliente
                : clienteDAO.listar()
        ) {

            if (
                    cliente.getIdCliente()
                            == idCliente
            ) {

                return cliente
                        .obtenerNombreCompleto();
            }
        }

        return String.valueOf(
                idCliente
        );
    }

    // =====================================================
    // NOMBRE USUARIO
    // =====================================================

    private String obtenerNombreUsuario(
            int idUsuario
    ) {

        for (
                Usuario usuario
                : usuarioDAO.listar()
        ) {

            if (
                    usuario.getIdUsuario()
                            == idUsuario
            ) {

                return usuario.getUsuario();
            }
        }

        return String.valueOf(
                idUsuario
        );
    }

    // =====================================================
    // CÓDIGO GARANTÍA
    // =====================================================

    private String obtenerCodigoGarantia(
            int idGarantia
    ) {

        for (
                Garantia garantia
                : garantiaDAO.listar()
        ) {

            if (
                    garantia.getIdGarantia()
                            == idGarantia
            ) {

                return garantia
                        .getCodigoGarantia();
            }
        }

        return String.valueOf(
                idGarantia
        );
    }

    // =====================================================
    // PRÉSTAMO SELECCIONADO
    // =====================================================

    private void cargarPrestamoSeleccionado() {

        int filaVista =
                tablaPrestamos
                        .getSelectedRow();

        if (filaVista < 0) {

            actualizarEstadoBotones();

            return;
        }

        int filaModelo =
                tablaPrestamos
                        .convertRowIndexToModel(
                                filaVista
                        );

        int idPrestamo =
                Integer.parseInt(
                        modeloTabla
                                .getValueAt(
                                        filaModelo,
                                        0
                                )
                                .toString()
                );

        Prestamo prestamo =
                prestamoDAO.buscarPorId(
                        idPrestamo
                );

        if (prestamo != null) {

            cargarPrestamoEnFormulario(
                    prestamo
            );
        }
    }

    // =====================================================
    // CARGAR EN FORMULARIO
    // =====================================================

    private void cargarPrestamoEnFormulario(
            Prestamo prestamo
    ) {

        txtIdPrestamo.setText(
                String.valueOf(
                        prestamo.getIdPrestamo()
                )
        );

        txtCodigoPrestamo.setText(
                prestamo.getCodigoPrestamo()
        );

      seleccionarItem(
        cmbCliente,
        prestamo.getIdCliente()
);

seleccionarItem(
        cmbUsuario,
        prestamo.getIdUsuario()
);

// Primero cargar las garantías del cliente
// y después seleccionar la garantía histórica.
cargarGarantias();

seleccionarItem(
        cmbGarantia,
        prestamo.getIdGarantia()
);
        txtMontoPrestamo.setText(
                String.valueOf(
                        prestamo.getMontoPrestamo()
                )
        );

        txtTasaInteres.setText(
                String.valueOf(
                        prestamo.getTasaInteres()
                )
        );

        txtPlazo.setText(
                String.valueOf(
                        prestamo.getPlazo()
                )
        );

        txtFechaPrestamo.setText(
                prestamo
                        .getFechaPrestamo()
                        .toString()
        );

        txtFechaVencimiento.setText(
                prestamo
                        .getFechaVencimiento()
                        .toString()
        );

        txtSaldoPendiente.setText(
                String.valueOf(
                        prestamo
                                .getSaldoPendiente()
                )
        );

        txtObservaciones.setText(
                valorSeguro(
                        prestamo
                                .getObservaciones()
                )
        );

        cmbEstado.setSelectedItem(
                prestamo.getEstado()
        );

        aplicarProteccionEdicion(prestamo);
        actualizarEstadoBotones();
    }

    // =====================================================
    // SELECCIONAR ITEM
    // =====================================================

    private void seleccionarItem(
            JComboBox<ItemCombo> combo,
            int id
    ) {

        for (
                int i = 0;
                i < combo.getItemCount();
                i++
        ) {

            ItemCombo item =
                    combo.getItemAt(i);

            if (
                    item.getId()
                            == id
            ) {

                combo.setSelectedIndex(
                        i
                );

                return;
            }
        }
    }

    // =====================================================
    // SELECCIONAR FILA
    // =====================================================

    private void seleccionarFila(
            int idPrestamo
    ) {

        for (
                int fila = 0;
                fila < modeloTabla.getRowCount();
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
                    idTabla
                            == idPrestamo
            ) {

                int filaVista =
                        tablaPrestamos
                                .convertRowIndexToView(
                                        fila
                                );

                tablaPrestamos
                        .setRowSelectionInterval(
                                filaVista,
                                filaVista
                        );

                tablaPrestamos
                        .scrollRectToVisible(
                                tablaPrestamos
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

        txtIdPrestamo.setText("");

        String siguienteCodigo =
                prestamoDAO
                        .generarSiguienteCodigo();

        if (
                siguienteCodigo != null
                && !siguienteCodigo.isBlank()
        ) {

            txtCodigoPrestamo.setText(
                    siguienteCodigo
            );

        } else {

            txtCodigoPrestamo.setText("");
        }

        txtMontoPrestamo.setText("");

        txtTasaInteres.setText("");

        txtPlazo.setText("");

        txtFechaPrestamo.setText(
                LocalDate.now()
                        .toString()
        );

        txtFechaVencimiento.setText("");

        txtSaldoPendiente.setText("");

        txtObservaciones.setText("");

        cmbEstado.setSelectedItem(
                "ACTIVO"
        );

        if (
                cmbCliente.getItemCount()
                        > 0
        ) {

            cmbCliente.setSelectedIndex(
                    0
            );
        }

        if (
                cmbUsuario.getItemCount()
                        > 0
        ) {

            cmbUsuario.setSelectedIndex(
                    0
            );
        }

        if (
                cmbGarantia.getItemCount()
                        > 0
        ) {

            cmbGarantia.setSelectedIndex(
                    0
            );
        }

        tablaPrestamos.clearSelection();

        habilitarCamposPrestamoNuevo();
        actualizarEstadoBotones();

        txtMontoPrestamo.requestFocus();
    }

    // =====================================================
    // ID SELECCIONADO DE COMBO
    // =====================================================

    private int obtenerIdCombo(
            JComboBox<ItemCombo> combo
    ) {

        Object seleccionado =
                combo.getSelectedItem();

        if (
                seleccionado instanceof ItemCombo
        ) {

            return ((ItemCombo) seleccionado)
                    .getId();
        }

        return 0;
    }

    // =====================================================
    // ID DEL PRÉSTAMO SELECCIONADO
    // =====================================================

    private int obtenerIdPrestamoSeleccionado() {

        int filaVista =
                tablaPrestamos.getSelectedRow();

        if (filaVista < 0) {

            return 0;
        }

        int filaModelo =
                tablaPrestamos
                        .convertRowIndexToModel(
                                filaVista
                        );

        Object valor =
                modeloTabla.getValueAt(
                        filaModelo,
                        0
                );

        if (valor == null) {

            return 0;
        }

        try {

            return Integer.parseInt(
                    valor.toString()
            );

        } catch (NumberFormatException e) {

            return 0;
        }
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

    private void aplicarProteccionEdicion(Prestamo prestamo) {
       boolean tieneMovimientos =
        prestamoDAO.tieneMovimientosFinancieros(
                prestamo.getIdPrestamo()
        );

boolean estadoFinal =
        "CANCELADO".equalsIgnoreCase(
                prestamo.getEstado()
        )
        || "ANULADO".equalsIgnoreCase(
                prestamo.getEstado()
        );

boolean protegido =
        tieneMovimientos
                || estadoFinal;

        txtMontoPrestamo.setEditable(!protegido);
        txtTasaInteres.setEditable(!protegido);
        txtPlazo.setEditable(!protegido);
        txtFechaPrestamo.setEditable(!protegido);
        txtSaldoPendiente.setEditable(!protegido);
        cmbCliente.setEnabled(!protegido);
        cmbGarantia.setEnabled(!protegido);
        cmbEstado.setEnabled(!protegido);
        btnCalcular.setEnabled(!protegido);

        JTextField[] campos = {txtMontoPrestamo, txtTasaInteres,
                txtPlazo, txtFechaPrestamo, txtSaldoPendiente};

        for (JTextField campo : campos) {
            if (protegido) aplicarEstiloCampoBloqueado(campo);
            else restaurarEstiloCampoEditable(campo);
        }

        txtObservaciones.setToolTipText(
        estadoFinal
                ? "Préstamo finalizado: sus datos están protegidos."
                : protegido
                        ? "Préstamo con movimientos: solo datos no financieros."
                        : null
);
    }

    private void habilitarCamposPrestamoNuevo() {
        txtMontoPrestamo.setEditable(true);
        txtTasaInteres.setEditable(true);
        txtPlazo.setEditable(true);
        txtFechaPrestamo.setEditable(true);
        txtSaldoPendiente.setEditable(true);
        cmbCliente.setEnabled(true);
        cmbGarantia.setEnabled(true);
        cmbEstado.setEnabled(true);
        btnCalcular.setEnabled(true);

        JTextField[] campos = {txtMontoPrestamo, txtTasaInteres,
                txtPlazo, txtFechaPrestamo, txtSaldoPendiente};
        for (JTextField campo : campos) restaurarEstiloCampoEditable(campo);
        txtObservaciones.setToolTipText(null);
    }

    private void restaurarEstiloCampoEditable(JTextField campo) {
        campo.setBackground(Color.WHITE);
        campo.setForeground(Color.BLACK);
    }

   // =====================================================
// ESTADO BOTONES
// =====================================================
// =====================================================
// ESTADO BOTONES
// =====================================================
   private void actualizarEstadoBotones() {

       boolean seleccionado = !txtIdPrestamo.getText().isBlank();

       btnGuardar.setEnabled(!seleccionado);
       btnActualizar.setEnabled(seleccionado);

       boolean puedeAnular = false;
       boolean puedeRematar = false;

       if (seleccionado) {
           try {
               int idPrestamo = Integer.parseInt(txtIdPrestamo.getText().trim());
               Prestamo prestamo = prestamoDAO.buscarPorId(idPrestamo);

               if (prestamo != null) {
                   boolean estadoPermitido = "ACTIVO".equalsIgnoreCase(prestamo.getEstado())
                           || "VENCIDO".equalsIgnoreCase(prestamo.getEstado());

                   boolean tieneMovimientos = prestamoDAO.tieneMovimientosFinancieros(idPrestamo);

                   puedeAnular = estadoPermitido && !tieneMovimientos;
                   puedeRematar = "VENCIDO".equalsIgnoreCase(prestamo.getEstado());
               }
           } catch (Exception e) {
               puedeAnular = false;
               puedeRematar = false;
           }
       }

       btnAnular.setEnabled(puedeAnular);
       btnRematar.setEnabled(puedeRematar);
   }

    // =====================================================
    // CONTRATO AUTOMÁTICO
    // =====================================================

    private boolean generarContratoPrestamo(
            Prestamo prestamo
    ) {

        try {

            Cliente cliente =
                    clienteDAO.buscarPorId(
                            prestamo.getIdCliente()
                    );

            if (cliente == null) {

                return false;
            }

            Garantia garantia =
                    garantiaDAO.buscarPorId(
                            prestamo.getIdGarantia()
                    );

            if (garantia == null) {

                return false;
            }

            File carpeta =
                    new File(
                            "reportes/contratos"
                    );

            if (!carpeta.exists()) {

                boolean creada =
                        carpeta.mkdirs();

                if (
                        !creada
                        && !carpeta.exists()
                ) {

                    return false;
                }
            }

            String nombreArchivo =
                    prestamo.getCodigoPrestamo()
                            + "-CONTRATO.pdf";

            String rutaArchivo =
                    new File(
                            carpeta,
                            nombreArchivo
                    ).getPath();

            return generadorContrato.generar(
                    prestamo,
                    cliente,
                    garantia,
                    usuarioAutenticado,
                    rutaArchivo
            );

        } catch (Exception e) {

            System.out.println(
                    "Ocurrió un error al generar el contrato."
            );

            e.printStackTrace();

            return false;
        }
    }
    // =====================================================
// REMATAR / VENDER GARANTÍA
// =====================================================

    private void rematarPrestamo() {
        if (txtIdPrestamo.getText().isBlank()) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione el préstamo vencido cuya garantía desea rematar.",
                    "Préstamo no seleccionado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idPrestamo = Integer.parseInt(txtIdPrestamo.getText().trim());
        Prestamo prestamo = prestamoDAO.buscarPorId(idPrestamo);

        if (prestamo == null || !"VENCIDO".equalsIgnoreCase(prestamo.getEstado())) {
            JOptionPane.showMessageDialog(this,
                    "Solo se pueden rematar garantías de préstamos en estado VENCIDO.",
                    "Operación no permitida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String codigoGarantia = obtenerCodigoGarantia(prestamo.getIdGarantia());

        String montoStr = JOptionPane.showInputDialog(
                this,
                "Préstamo: " + prestamo.getCodigoPrestamo() + "\n"
                        + "Garantía: " + codigoGarantia + "\n"
                        + "Saldo pendiente: Bs. " + PrestamoServicio.redondear(prestamo.getSaldoPendiente()) + "\n\n"
                        + "Ingrese el monto de venta/remate (Bs.):",
                "Rematar / Vender garantía",
                JOptionPane.QUESTION_MESSAGE
        );

        if (montoStr == null || montoStr.isBlank()) {
            return;
        }

        double montoVenta;
        try {
            montoVenta = Double.parseDouble(montoStr.trim());
            if (montoVenta <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese un monto de venta válido mayor a 0.",
                    "Monto incorrecto", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String observacion = JOptionPane.showInputDialog(
                this,
                "Observación o nombre del comprador (opcional):",
                "Observación de venta",
                JOptionPane.QUESTION_MESSAGE
        );

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Confirma rematar/vender la garantía?\n\n"
                        + "Préstamo: " + prestamo.getCodigoPrestamo() + " → pasará a CANCELADO (saldo 0)\n"
                        + "Garantía: " + codigoGarantia + " → pasará a VENDIDA (definitivo)\n"
                        + "Monto de venta: Bs. " + PrestamoServicio.redondear(montoVenta) + "\n\n"
                        + "Esta acción no se puede deshacer.",
                "Confirmar remate",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        boolean exito = prestamoDAO.rematarGarantia(
                idPrestamo,
                prestamo.getIdGarantia(),
                PrestamoServicio.redondear(montoVenta),
                observacion,
                usuarioAutenticado.getIdUsuario()
        );

        if (exito) {
            JOptionPane.showMessageDialog(this,
                    "Garantía " + codigoGarantia + " vendida correctamente.\n"
                            + "El préstamo " + prestamo.getCodigoPrestamo() + " quedó CANCELADO.",
                    "Remate exitoso", JOptionPane.INFORMATION_MESSAGE);
            cargarClientes();
            cargarGarantias();
            cargarPrestamos();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo completar el remate de la garantía.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}