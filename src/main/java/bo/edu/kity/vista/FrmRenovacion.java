package bo.edu.kity.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.time.LocalDate;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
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
import bo.edu.kity.dao.PrestamoDAO;
import bo.edu.kity.dao.RenovacionDAO;
import bo.edu.kity.modelo.Cliente;
import bo.edu.kity.modelo.ItemCombo;
import bo.edu.kity.modelo.Prestamo;
import bo.edu.kity.modelo.Renovacion;
import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.reporte.GeneradorRenovacion;
import bo.edu.kity.servicio.RenovacionServicio;

public class FrmRenovacion extends JInternalFrame {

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

    // =====================================================
    // CAMPOS
    // =====================================================

    private final JComboBox<ItemCombo> cmbPrestamo;

    private final JTextField txtCapitalBase;
    private final JTextField txtTasaInteres;
    private final JTextField txtMontoInteres;
    private final JTextField txtVencimientoActual;
    private final JTextField txtNuevoInteres;
    private final JTextField txtNuevoTotal;
    private final JTextField txtNuevoVencimiento;
    private final JTextField txtObservaciones;

    // =====================================================
    // BOTONES
    // =====================================================

    private final JButton btnCalcular;
    private final JButton btnRenovar;
    private final JButton btnLimpiar;

    // =====================================================
    // DAO Y SERVICIOS
    // =====================================================

    private final PrestamoDAO prestamoDAO;
    private final RenovacionDAO renovacionDAO;
    private final ClienteDAO clienteDAO;

    private final RenovacionServicio renovacionServicio;

    private final GeneradorRenovacion generadorRenovacion;

    private final Usuario usuarioAutenticado;

    // =====================================================
    // TABLA
    // =====================================================

    private final JTable tablaRenovaciones;
    private final DefaultTableModel modeloTablaRenovaciones;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmRenovacion(
            Usuario usuarioAutenticado
    ) {

        super(
                "Renovación de Contrato",
                true,
                true,
                true,
                true
        );

        this.usuarioAutenticado =
                usuarioAutenticado;

        prestamoDAO =
                new PrestamoDAO();

        renovacionDAO =
                new RenovacionDAO();

        clienteDAO =
                new ClienteDAO();

        renovacionServicio =
                new RenovacionServicio();

        generadorRenovacion =
                new GeneradorRenovacion();

        setSize(
                1050,
                700
        );

        setMinimumSize(
                new Dimension(
                        900,
                        580
                )
        );

        // =================================================
        // CAMPOS
        // =================================================

        cmbPrestamo =
                new JComboBox<>();

        txtCapitalBase =
                new JTextField(18);

        txtTasaInteres =
                new JTextField(18);

        txtMontoInteres =
                new JTextField(18);

        txtVencimientoActual =
                new JTextField(18);

        txtNuevoInteres =
                new JTextField(18);

        txtNuevoTotal =
                new JTextField(18);

        txtNuevoVencimiento =
                new JTextField(18);

        txtObservaciones =
                new JTextField(18);

        txtCapitalBase.setEditable(false);
        txtTasaInteres.setEditable(false);
        txtMontoInteres.setEditable(false);
        txtVencimientoActual.setEditable(false);
        txtNuevoInteres.setEditable(false);
        txtNuevoTotal.setEditable(false);
        txtNuevoVencimiento.setEditable(false);

        aplicarEstiloCampoBloqueado(
                txtCapitalBase
        );

        aplicarEstiloCampoBloqueado(
                txtTasaInteres
        );

        aplicarEstiloCampoBloqueado(
                txtMontoInteres
        );

        aplicarEstiloCampoBloqueado(
                txtVencimientoActual
        );

        aplicarEstiloCampoBloqueado(
                txtNuevoInteres
        );

        aplicarEstiloCampoBloqueado(
                txtNuevoTotal
        );

        aplicarEstiloCampoBloqueado(
                txtNuevoVencimiento
        );

        // =================================================
        // BOTONES
        // =================================================

        btnCalcular =
                new JButton(
                        "Calcular"
                );

        btnRenovar =
                new JButton(
                        "Renovar contrato"
                );

        btnLimpiar =
                new JButton(
                        "Limpiar"
                );

        configurarBoton(
                btnCalcular
        );

        configurarBoton(
                btnRenovar
        );

        configurarBoton(
                btnLimpiar
        );

        // =================================================
        // TABLA
        // =================================================

        modeloTablaRenovaciones =
                new DefaultTableModel(
                        new Object[]{
                                "Código",
                                "N°",
                                "Fecha",
                                "Capital",
                                "Tasa %",
                                "Interés pagado",
                                "Venc. anterior",
                                "Nuevo vencimiento"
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

        tablaRenovaciones =
                new JTable(
                        modeloTablaRenovaciones
                );

        tablaRenovaciones.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tablaRenovaciones.setAutoCreateRowSorter(
                true
        );

        configurarTabla();

        construirInterfaz();

        configurarEventos();

        cargarPrestamosActivos();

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

        panelCentro.setOpaque(false);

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

        panelSuperior.setOpaque(false);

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
        // HISTORIAL
        // =================================================

        JScrollPane scrollHistorial =
                new JScrollPane(
                        tablaRenovaciones
                );

        scrollHistorial.setPreferredSize(
                new Dimension(
                        950,
                        300
                )
        );

        scrollHistorial.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        " Historial de renovaciones "
                )
        );

        scrollHistorial
                .getViewport()
                .setBackground(
                        Color.WHITE
                );

        panelCentro.add(
                scrollHistorial,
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

        textos.setOpaque(false);

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor =
                GridBagConstraints.WEST;

        JLabel lblTitulo =
                new JLabel(
                        "RENOVACIÓN DE CONTRATO"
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
                        "Pago de interés y extensión del vencimiento del préstamo"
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
    // FORMULARIO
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
        // PRÉSTAMO
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.weightx = 1;

        panel.add(
                crearTituloSeccion(
                        "Información del préstamo"
                ),
                gbc
        );

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        panel.add(
                crearLabel(
                        "Préstamo:"
                ),
                gbc
        );

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;

        cmbPrestamo.setPreferredSize(
                new Dimension(
                        500,
                        30
                )
        );

        panel.add(
                cmbPrestamo,
                gbc
        );

        gbc.gridwidth = 1;

        // =================================================
        // DATOS FINANCIEROS
        // =================================================

        agregarCampo(
                panel,
                gbc,
                0,
                2,
                "Capital pendiente:",
                txtCapitalBase
        );

        agregarCampo(
                panel,
                gbc,
                2,
                2,
                "Tasa de interés (%):",
                txtTasaInteres
        );

        agregarCampo(
                panel,
                gbc,
                0,
                3,
                "Interés pendiente anterior:",
                txtMontoInteres
        );

        agregarCampo(
                panel,
                gbc,
                2,
                3,
                "Vencimiento actual:",
                txtVencimientoActual
        );

        // =================================================
        // RENOVACIÓN
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;

        JLabel lblRenovacion =
                crearTituloSeccion(
                        "Datos de la renovación"
                );

        lblRenovacion.setBorder(
                new EmptyBorder(
                        12,
                        0,
                        2,
                        0
                )
        );

        panel.add(
                lblRenovacion,
                gbc
        );

        gbc.gridwidth = 1;

        agregarCampo(
                panel,
                gbc,
                0,
                5,
                "Nuevo interés del período:",
                txtNuevoInteres
        );

        agregarCampo(
                panel,
                gbc,
                2,
                5,
                "Nuevo total pendiente:",
                txtNuevoTotal
        );

        agregarCampo(
                panel,
                gbc,
                0,
                6,
                "Nuevo vencimiento:",
                txtNuevoVencimiento
        );

        agregarCampo(
                panel,
                gbc,
                2,
                6,
                "Observaciones:",
                txtObservaciones
        );

        gbc.gridx = 2;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.weightx = 1;

        panel.add(
                btnCalcular,
                gbc
        );

        return panel;
    }

    // =====================================================
    // BOTONES
    // =====================================================

    private JPanel crearPanelBotones() {

        JPanel panel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                12,
                                6
                        )
                );

        panel.setOpaque(false);

        panel.add(
                btnRenovar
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

        gbc.gridx = columna;
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.weightx = 0;

        panel.add(
                crearLabel(
                        texto
                ),
                gbc
        );

        gbc.gridx =
                columna + 1;

        gbc.weightx = 1;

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
                        150,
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

        tablaRenovaciones.setRowHeight(
                30
        );

        tablaRenovaciones.setFillsViewportHeight(
                true
        );

        tablaRenovaciones.setGridColor(
                new Color(
                        225,
                        228,
                        233
                )
        );

        tablaRenovaciones.setShowHorizontalLines(
                true
        );

        tablaRenovaciones.setShowVerticalLines(
                false
        );

        JTableHeader encabezado =
                tablaRenovaciones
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

        DefaultTableCellRenderer centro =
                new DefaultTableCellRenderer();

        centro.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        for (
                int i = 0;
                i < tablaRenovaciones
                        .getColumnCount();
                i++
        ) {

            tablaRenovaciones
                    .getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(
                            centro
                    );
        }

        tablaRenovaciones
                .getColumnModel()
                .getColumn(0)
                .setPreferredWidth(
                        95
                );

        tablaRenovaciones
                .getColumnModel()
                .getColumn(1)
                .setPreferredWidth(
                        45
                );

        tablaRenovaciones
                .getColumnModel()
                .getColumn(6)
                .setPreferredWidth(
                        120
                );

        tablaRenovaciones
                .getColumnModel()
                .getColumn(7)
                .setPreferredWidth(
                        120
                );
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {

        cmbPrestamo.addActionListener(
                e -> cargarDatosPrestamo()
        );

        btnCalcular.addActionListener(
                e -> calcularRenovacion()
        );

        btnRenovar.addActionListener(
                e -> renovarContrato()
        );

        btnLimpiar.addActionListener(
                e -> limpiarFormulario()
        );
    }

    // =====================================================
    // PRÉSTAMOS ACTIVO / VENCIDO
    // ÚLTIMO → PRIMERO
    // =====================================================

    private void cargarPrestamosActivos() {

        cmbPrestamo.removeAllItems();

        prestamoDAO.actualizarEstadosPorFecha();

        List<Prestamo> prestamos =
                prestamoDAO.listar();

        for (
                int i = prestamos.size() - 1;
                i >= 0;
                i--
        ) {

            Prestamo prestamo =
                    prestamos.get(i);

            String estado =
                    prestamo.getEstado();

            boolean puedeRenovar =
                    "ACTIVO".equalsIgnoreCase(
                            estado
                    )
                    ||
                    "VENCIDO".equalsIgnoreCase(
                            estado
                    );

            if (
                    puedeRenovar
                    && prestamo
                            .getSaldoPendiente()
                            > 0
            ) {

                double total =
                        redondear(
                                prestamo
                                        .getSaldoPendiente()
                                        + prestamo
                                                .getInteresPendiente()
                        );

                cmbPrestamo.addItem(
                        new ItemCombo(
                                prestamo.getIdPrestamo(),
                                prestamo.getCodigoPrestamo()
                                        + " - "
                                        + estado
                                        + " - Total Bs. "
                                        + total
                        )
                );
            }
        }

        if (
                cmbPrestamo.getItemCount()
                        > 0
        ) {

            cmbPrestamo.setSelectedIndex(
                    0
            );
        }
    }

    // =====================================================
    // DATOS DEL PRÉSTAMO
    // =====================================================

    private void cargarDatosPrestamo() {

        ItemCombo item =
                (ItemCombo)
                        cmbPrestamo
                                .getSelectedItem();

        if (item == null) {

            limpiarDatosPrestamo();

            return;
        }

        Prestamo prestamo =
                prestamoDAO.buscarPorId(
                        item.getId()
                );

        if (prestamo == null) {

            limpiarDatosPrestamo();

            return;
        }

        txtCapitalBase.setText(
                String.valueOf(
                        redondear(
                                prestamo
                                        .getSaldoPendiente()
                        )
                )
        );

        txtTasaInteres.setText(
                String.valueOf(
                        prestamo
                                .getTasaInteres()
                )
        );

        txtMontoInteres.setText(
                String.valueOf(
                        redondear(
                                prestamo
                                        .getInteresPendiente()
                        )
                )
        );

        txtVencimientoActual.setText(
                prestamo
                        .getFechaVencimiento()
                        .toString()
        );

        calcularRenovacion();

        cargarHistorialRenovaciones(
                prestamo.getIdPrestamo()
        );
    }

    // =====================================================
    // CALCULAR
    // =====================================================

    private void calcularRenovacion() {

        try {

            double capital =
                    Double.parseDouble(
                            txtCapitalBase
                                    .getText()
                                    .trim()
                    );

            double tasa =
                    Double.parseDouble(
                            txtTasaInteres
                                    .getText()
                                    .trim()
                    );

            double nuevoInteres =
                    redondear(
                            capital
                                    * tasa
                                    / 100.0
                    );

            double nuevoTotal =
                    redondear(
                            capital
                                    + nuevoInteres
                    );

            txtNuevoInteres.setText(
                    String.valueOf(
                            nuevoInteres
                    )
            );

            txtNuevoTotal.setText(
                    String.valueOf(
                            nuevoTotal
                    )
            );

            LocalDate vencimiento =
                    LocalDate.parse(
                            txtVencimientoActual
                                    .getText()
                                    .trim()
                    );

            LocalDate nuevoVencimiento =
                    vencimiento.plusMonths(
                            1
                    );

            txtNuevoVencimiento.setText(
                    nuevoVencimiento
                            .toString()
            );

        } catch (Exception e) {

            txtNuevoInteres.setText("");

            txtNuevoTotal.setText("");

            txtNuevoVencimiento.setText("");
        }
    }

    // =====================================================
    // RENOVAR
    // =====================================================

    private void renovarContrato() {

        ItemCombo item =
                (ItemCombo)
                        cmbPrestamo
                                .getSelectedItem();

        if (item == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un préstamo "
                            + "activo o vencido.",
                    "Préstamo obligatorio",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Prestamo prestamo =
                prestamoDAO.buscarPorId(
                        item.getId()
                );

        if (prestamo == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo obtener "
                            + "el préstamo seleccionado.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        boolean estadoPermitido =
                "ACTIVO".equalsIgnoreCase(
                        prestamo.getEstado()
                )
                ||
                "VENCIDO".equalsIgnoreCase(
                        prestamo.getEstado()
                );

        if (!estadoPermitido) {

            JOptionPane.showMessageDialog(
                    this,
                    "El préstamo no puede renovarse.\n"
                            + "Estado actual: "
                            + prestamo.getEstado(),
                    "Renovación no permitida",
                    JOptionPane.WARNING_MESSAGE
            );

            cargarPrestamosActivos();

            limpiarFormulario();

            return;
        }

        calcularRenovacion();

        if (
                txtMontoInteres
                        .getText()
                        .isBlank()
                ||
                txtNuevoInteres
                        .getText()
                        .isBlank()
                ||
                txtNuevoTotal
                        .getText()
                        .isBlank()
                ||
                txtNuevoVencimiento
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudieron obtener "
                            + "los datos de renovación.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        double interesActual =
                redondear(
                        prestamo
                                .getInteresPendiente()
                );

        double capitalActual =
                redondear(
                        prestamo
                                .getSaldoPendiente()
                );

        double nuevoInteres =
                redondear(
                        Double.parseDouble(
                                txtNuevoInteres
                                        .getText()
                                        .trim()
                        )
                );

        double nuevoTotal =
                redondear(
                        Double.parseDouble(
                                txtNuevoTotal
                                        .getText()
                                        .trim()
                        )
                );

        String observaciones =
                txtObservaciones
                        .getText()
                        .trim();

        int respuesta =
                JOptionPane.showConfirmDialog(
                        this,
                        "¿Registrar la renovación?\n\n"
                                + "Interés pendiente anterior: Bs. "
                                + interesActual
                                + "\nCapital que se mantiene: Bs. "
                                + capitalActual
                                + "\nNuevo interés del período: Bs. "
                                + nuevoInteres
                                + "\nNuevo total pendiente: Bs. "
                                + nuevoTotal
                                + "\nNuevo vencimiento: "
                                + txtNuevoVencimiento.getText()
                                + "\n\nEl capital pendiente "
                                + "no será modificado.",
                        "Confirmar renovación",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                respuesta
                        != JOptionPane.YES_OPTION
        ) {

            return;
        }

        boolean resultado =
                renovacionServicio.registrarRenovacion(
                        item.getId(),
                        usuarioAutenticado
                                .getIdUsuario(),
                        observaciones.isBlank()
                                ? null
                                : observaciones
                );

        if (resultado) {

            boolean constanciaGenerada =
                    generarConstanciaRenovacion(
                            item.getId()
                    );

            if (constanciaGenerada) {

                JOptionPane.showMessageDialog(
                        this,
                        "Contrato renovado correctamente.\n"
                                + "Constancia generada correctamente.\n\n"
                                + "Interés pendiente anterior pagado: Bs. "
                                + interesActual
                                + "\nCapital pendiente: Bs. "
                                + capitalActual
                                + "\nNuevo interés pendiente: Bs. "
                                + nuevoInteres
                                + "\nNuevo total pendiente: Bs. "
                                + nuevoTotal
                                + "\nNuevo vencimiento: "
                                + txtNuevoVencimiento
                                        .getText(),
                        "Renovación exitosa",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Contrato renovado correctamente,\n"
                                + "pero no se pudo generar "
                                + "la constancia PDF.",
                        "Renovación registrada",
                        JOptionPane.WARNING_MESSAGE
                );
            }

            cargarPrestamosActivos();

            limpiarFormulario();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar "
                            + "la renovación.\n"
                            + "Verifique que el préstamo "
                            + "esté ACTIVO o VENCIDO "
                            + "y tenga capital pendiente.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            cargarPrestamosActivos();
        }
    }

    // =====================================================
    // LIMPIAR
    // =====================================================

    private void limpiarFormulario() {

        txtObservaciones.setText("");

        txtMontoInteres.setText("");

        txtNuevoInteres.setText("");

        txtNuevoTotal.setText("");

        txtNuevoVencimiento.setText("");

        if (
                cmbPrestamo.getItemCount()
                        > 0
        ) {

            cmbPrestamo.setSelectedIndex(
                    0
            );

            cargarDatosPrestamo();

        } else {

            limpiarDatosPrestamo();
        }
    }

    private void limpiarDatosPrestamo() {

        txtCapitalBase.setText("");

        txtTasaInteres.setText("");

        txtMontoInteres.setText("");

        txtVencimientoActual.setText("");

        txtNuevoInteres.setText("");

        txtNuevoTotal.setText("");

        txtNuevoVencimiento.setText("");

        modeloTablaRenovaciones.setRowCount(
                0
        );
    }

    // =====================================================
    // HISTORIAL
    // =====================================================

    private void cargarHistorialRenovaciones(
            int idPrestamo
    ) {

        modeloTablaRenovaciones.setRowCount(
                0
        );

        List<Renovacion> renovaciones =
                renovacionDAO.listarPorPrestamo(
                        idPrestamo
                );

        for (
                int i = renovaciones.size() - 1;
                i >= 0;
                i--
        ) {

            Renovacion renovacion =
                    renovaciones.get(i);

            modeloTablaRenovaciones.addRow(
                    new Object[]{
                            renovacion.getCodigoRenovacion(),
                            renovacion.getNumeroRenovacion(),
                            renovacion.getFechaRenovacion(),
                            renovacion.getCapitalBase(),
                            renovacion.getTasaInteres(),
                            renovacion.getMontoInteres(),
                            renovacion.getFechaVencimientoAnterior(),
                            renovacion.getNuevaFechaVencimiento()
                    }
            );
        }
    }

    // =====================================================
    // GENERAR CONSTANCIA
    // =====================================================

    private boolean generarConstanciaRenovacion(
            int idPrestamo
    ) {

        try {

            Prestamo prestamo =
                    prestamoDAO.buscarPorId(
                            idPrestamo
                    );

            if (prestamo == null) {

                return false;
            }

            Cliente cliente =
                    clienteDAO.buscarPorId(
                            prestamo.getIdCliente()
                    );

            if (cliente == null) {

                return false;
            }

            List<Renovacion> renovaciones =
                    renovacionDAO.listarPorPrestamo(
                            idPrestamo
                    );

            if (renovaciones.isEmpty()) {

                return false;
            }

            Renovacion renovacion =
                    renovaciones.get(
                            renovaciones.size() - 1
                    );

            File carpeta =
                    new File(
                            "reportes/renovaciones"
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
                    renovacion
                            .getCodigoRenovacion()
                            + ".pdf";

            String rutaArchivo =
                    new File(
                            carpeta,
                            nombreArchivo
                    ).getPath();

            return generadorRenovacion.generar(
                    renovacion,
                    prestamo,
                    cliente,
                    usuarioAutenticado,
                    rutaArchivo
            );

        } catch (Exception e) {

            System.out.println(
                    "Ocurrió un error al generar "
                            + "la constancia de renovación."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // REDONDEAR
    // =====================================================

    private double redondear(
            double valor
    ) {

        return Math.round(
                valor * 100.0
        ) / 100.0;
    }
}