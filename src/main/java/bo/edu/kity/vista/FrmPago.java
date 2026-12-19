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
import bo.edu.kity.dao.PagoDAO;
import bo.edu.kity.dao.PrestamoDAO;
import bo.edu.kity.modelo.Cliente;
import bo.edu.kity.modelo.ItemCombo;
import bo.edu.kity.modelo.Pago;
import bo.edu.kity.modelo.Prestamo;
import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.reporte.GeneradorReciboPago;
import bo.edu.kity.servicio.PrestamoServicio;

public class FrmPago extends JInternalFrame {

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

    private final JTextField txtCapitalPendiente;
    private final JTextField txtInteresPrestamo;
    private final JTextField txtSaldoActual;
    private final JTextField txtMontoPago;
    private final JTextField txtSaldoRestante;
    private final JTextField txtNumeroRecibo;
    private final JTextField txtFechaPago;
    private final JTextField txtTipoPago;
    private final JTextField txtObservaciones;

    // =====================================================
    // BOTONES
    // =====================================================

    private final JButton btnCalcular;
    private final JButton btnRegistrar;
    private final JButton btnLimpiar;

    // =====================================================
    // HISTORIAL DE PAGOS
    // =====================================================

    private final JTable tablaHistorialPagos;
    private final DefaultTableModel modeloHistorialPagos;

    // =====================================================
    // DAO Y SERVICIOS
    // =====================================================

    private final PrestamoDAO prestamoDAO;
    private final PagoDAO pagoDAO;
    private final ClienteDAO clienteDAO;

    private final PrestamoServicio prestamoServicio;

    private final GeneradorReciboPago generadorReciboPago;

    private final Usuario usuarioAutenticado;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmPago(
            Usuario usuarioAutenticado
    ) {

        super(
                "Gestión de Pagos",
                true,
                true,
                true,
                true
        );

        this.usuarioAutenticado =
                usuarioAutenticado;

        prestamoDAO =
                new PrestamoDAO();

        pagoDAO =
                new PagoDAO();

        clienteDAO =
                new ClienteDAO();

        prestamoServicio =
                new PrestamoServicio();

        generadorReciboPago =
                new GeneradorReciboPago();

        setSize(
                900,
                650
        );

        setMinimumSize(
                new Dimension(
                        760,
                        550
                )
        );

        // =================================================
        // CAMPOS
        // =================================================

        cmbPrestamo =
                new JComboBox<>();

        txtCapitalPendiente =
                new JTextField(18);

        txtInteresPrestamo =
                new JTextField(18);

        txtSaldoActual =
                new JTextField(18);

        txtMontoPago =
                new JTextField(18);

        txtSaldoRestante =
                new JTextField(18);

        txtNumeroRecibo =
                new JTextField(18);

        txtFechaPago =
                new JTextField(18);

        txtTipoPago =
                new JTextField(18);

        txtObservaciones =
                new JTextField(18);

        // =================================================
        // CAMPOS BLOQUEADOS
        // =================================================

        txtCapitalPendiente.setEditable(false);
        txtInteresPrestamo.setEditable(false);
        txtSaldoActual.setEditable(false);
        txtSaldoRestante.setEditable(false);
        txtNumeroRecibo.setEditable(false);
        txtTipoPago.setEditable(false);

        aplicarEstiloCampoBloqueado(
                txtCapitalPendiente
        );

        aplicarEstiloCampoBloqueado(
                txtInteresPrestamo
        );

        aplicarEstiloCampoBloqueado(
                txtSaldoActual
        );

        aplicarEstiloCampoBloqueado(
                txtSaldoRestante
        );

        aplicarEstiloCampoBloqueado(
                txtNumeroRecibo
        );

        aplicarEstiloCampoBloqueado(
                txtTipoPago
        );

        txtFechaPago.setText(
                LocalDate.now()
                        .toString()
        );

        // =================================================
        // BOTONES
        // =================================================

        btnCalcular =
                new JButton(
                        "Calcular"
                );

        btnRegistrar =
                new JButton(
                        "Registrar pago"
                );

        btnLimpiar =
                new JButton(
                        "Limpiar"
                );

        configurarBoton(
                btnCalcular
        );

        configurarBoton(
                btnRegistrar
        );

        configurarBoton(
                btnLimpiar
        );

        // =================================================
        // TABLA HISTORIAL
        // =================================================

        modeloHistorialPagos =
                new DefaultTableModel(
                        new Object[]{
                                "Recibo",
                                "Fecha",
                                "Pago",
                                "Interés",
                                "Capital",
                                "Saldo",
                                "Tipo"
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

        tablaHistorialPagos =
                new JTable(
                        modeloHistorialPagos
                );

        tablaHistorialPagos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tablaHistorialPagos.setAutoCreateRowSorter(
                true
        );

        configurarTablaHistorial();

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
        // FORMULARIO
        // =================================================

        JPanel panelFormulario =
                crearPanelFormulario();

        JPanel panelBotones =
                crearPanelBotones();

        JPanel panelCentro =
                new JPanel(
                        new BorderLayout(
                                0,
                                12
                        )
                );

        panelCentro.setOpaque(false);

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

        JScrollPane scrollHistorial =
                new JScrollPane(
                        tablaHistorialPagos
                );

        scrollHistorial.setPreferredSize(
                new Dimension(
                        820,
                        220
                )
        );

        scrollHistorial.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        " Historial de pagos del préstamo seleccionado "
                )
        );

        scrollHistorial.getViewport()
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
                        "GESTIÓN DE PAGOS"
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
                        "Registro de pagos, abonos y cancelación de préstamos"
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
        // DATOS DEL PRÉSTAMO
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

        // Préstamo ocupa ancho completo
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        JLabel lblPrestamo =
                crearLabel(
                        "Préstamo:"
                );

        panel.add(
                lblPrestamo,
                gbc
        );

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;

        cmbPrestamo.setPreferredSize(
                new Dimension(
                        480,
                        30
                )
        );

        panel.add(
                cmbPrestamo,
                gbc
        );

        gbc.gridwidth = 1;

        // =================================================
        // CAPITAL / INTERÉS
        // =================================================

        agregarCampo(
                panel,
                gbc,
                0,
                2,
                "Capital pendiente:",
                txtCapitalPendiente
        );

        agregarCampo(
                panel,
                gbc,
                2,
                2,
                "Interés pendiente:",
                txtInteresPrestamo
        );

        agregarCampo(
                panel,
                gbc,
                0,
                3,
                "Total a pagar:",
                txtSaldoActual
        );

        agregarCampo(
                panel,
                gbc,
                2,
                3,
                "Número recibo:",
                txtNumeroRecibo
        );

        // =================================================
        // DATOS DEL PAGO
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 4;

        JLabel lblDatosPago =
                crearTituloSeccion(
                        "Datos del pago"
                );

        lblDatosPago.setBorder(
                new EmptyBorder(
                        12,
                        0,
                        2,
                        0
                )
        );

        panel.add(
                lblDatosPago,
                gbc
        );

        gbc.gridwidth = 1;

        agregarCampo(
                panel,
                gbc,
                0,
                5,
                "Fecha del pago:",
                txtFechaPago
        );

        agregarCampo(
                panel,
                gbc,
                2,
                5,
                "Monto del pago:",
                txtMontoPago
        );

        agregarCampo(
                panel,
                gbc,
                0,
                6,
                "Saldo restante:",
                txtSaldoRestante
        );

        agregarCampo(
                panel,
                gbc,
                2,
                6,
                "Tipo de pago:",
                txtTipoPago
        );

        agregarCampo(
                panel,
                gbc,
                0,
                7,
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
    // PANEL BOTONES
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
                btnRegistrar
        );

        panel.add(
                btnLimpiar
        );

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
    // LABEL
    // =====================================================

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

    // =====================================================
    // CAMPO BLOQUEADO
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
    // BOTÓN
    // =====================================================

    private void configurarBoton(
            JButton boton
    ) {

        boton.setPreferredSize(
                new Dimension(
                        145,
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
    // TABLA HISTORIAL
    // =====================================================

    private void configurarTablaHistorial() {

        tablaHistorialPagos.setRowHeight(
                28
        );

        tablaHistorialPagos.setFillsViewportHeight(
                true
        );

        tablaHistorialPagos.setShowHorizontalLines(
                true
        );

        tablaHistorialPagos.setShowVerticalLines(
                false
        );

        tablaHistorialPagos.setGridColor(
                new Color(
                        225,
                        228,
                        233
                )
        );

        JTableHeader encabezado =
                tablaHistorialPagos.getTableHeader();

        encabezado.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        DefaultTableCellRenderer centro =
                new DefaultTableCellRenderer();

        centro.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        for (
                int i = 0;
                i < tablaHistorialPagos.getColumnCount();
                i++
        ) {
            tablaHistorialPagos
                    .getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(
                            centro
                    );
        }
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {

        cmbPrestamo.addActionListener(
                e -> cargarSaldoPrestamo()
        );

        btnCalcular.addActionListener(
                e -> calcularPago()
        );

        btnLimpiar.addActionListener(
                e -> limpiarFormulario()
        );

        btnRegistrar.addActionListener(
                e -> registrarPago()
        );
    }

    // =====================================================
    // CARGAR PRÉSTAMOS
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

            boolean puedePagar =
                    "ACTIVO".equalsIgnoreCase(
                            estado
                    )
                            ||
                            "VENCIDO".equalsIgnoreCase(
                                    estado
                            );

            if (
                    puedePagar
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
    // CARGAR SALDO
    // =====================================================

    private void cargarSaldoPrestamo() {

        ItemCombo item =
                (ItemCombo)
                        cmbPrestamo
                                .getSelectedItem();

        if (item == null) {

            txtCapitalPendiente.setText("");
            txtInteresPrestamo.setText("");
            txtSaldoActual.setText("");

            modeloHistorialPagos.setRowCount(0);

            return;
        }

        Prestamo prestamo =
                prestamoDAO.buscarPorId(
                        item.getId()
                );

        if (prestamo == null) {

            txtCapitalPendiente.setText("");
            txtInteresPrestamo.setText("");
            txtSaldoActual.setText("");

            modeloHistorialPagos.setRowCount(0);

            return;
        }

        double capital =
                redondear(
                        prestamo
                                .getSaldoPendiente()
                );

        double interes =
                redondear(
                        prestamo
                                .getInteresPendiente()
                );

        double totalPagar =
                redondear(
                        capital + interes
                );

        txtCapitalPendiente.setText(
                String.valueOf(
                        capital
                )
        );

        txtInteresPrestamo.setText(
                String.valueOf(
                        interes
                )
        );

        txtSaldoActual.setText(
                String.valueOf(
                        totalPagar
                )
        );

        txtMontoPago.setText("");

        txtSaldoRestante.setText("");

        txtTipoPago.setText("");

        cargarHistorialPagos(
                prestamo.getIdPrestamo()
        );
    }

    // =====================================================
    // HISTORIAL DE PAGOS
    // ÚLTIMO → PRIMERO
    // =====================================================

    private void cargarHistorialPagos(
            int idPrestamo
    ) {

        modeloHistorialPagos.setRowCount(
                0
        );

        List<Pago> pagos =
                pagoDAO.listarPorPrestamo(
                        idPrestamo
                );

        for (
                int i = pagos.size() - 1;
                i >= 0;
                i--
        ) {

            Pago pago =
                    pagos.get(i);

            modeloHistorialPagos.addRow(
                    new Object[]{
                            pago.getNumeroRecibo(),
                            pago.getFechaPago(),
                            pago.getMontoPago(),
                            pago.getMontoInteres(),
                            pago.getMontoCapital(),
                            pago.getSaldoRestante(),
                            pago.getTipoPago()
                    }
            );
        }

        modeloHistorialPagos.fireTableDataChanged();

        tablaHistorialPagos.revalidate();
        tablaHistorialPagos.repaint();
    }

    // =====================================================
    // CALCULAR PAGO
    // =====================================================

    private void calcularPago() {

        try {

            double saldo =
                    Double.parseDouble(
                            txtSaldoActual
                                    .getText()
                                    .trim()
                    );

            double monto =
                    Double.parseDouble(
                            txtMontoPago
                                    .getText()
                                    .trim()
                    );

            if (monto <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "El monto debe ser mayor que cero.",
                        "Monto incorrecto",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (monto > saldo) {

                JOptionPane.showMessageDialog(
                        this,
                        "El pago no puede ser mayor "
                                + "al total pendiente.",
                        "Monto incorrecto",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            double restante =
                    redondear(
                            saldo - monto
                    );

            if (
                    Math.abs(restante)
                            < 0.000001
            ) {

                restante = 0;
            }

            txtSaldoRestante.setText(
                    String.valueOf(
                            restante
                    )
            );

            txtTipoPago.setText(
                    restante == 0
                            ? "PAGO TOTAL"
                            : "PAGO PARCIAL"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese un monto válido.",
                    "Dato incorrecto",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // =====================================================
    // LIMPIAR
    // =====================================================

    private void limpiarFormulario() {

        txtMontoPago.setText("");

        txtSaldoRestante.setText("");

        txtTipoPago.setText("");

        txtObservaciones.setText("");

        txtFechaPago.setText(
                LocalDate.now()
                        .toString()
        );

        cargarSiguienteNumeroRecibo();

        if (
                cmbPrestamo.getItemCount()
                        > 0
        ) {

            cmbPrestamo.setSelectedIndex(
                    0
            );

            cargarSaldoPrestamo();

        } else {

            txtCapitalPendiente.setText("");
            txtInteresPrestamo.setText("");
            txtSaldoActual.setText("");
        }

        txtMontoPago.requestFocus();
    }

    // =====================================================
    // REGISTRAR PAGO
    // =====================================================

    private void registrarPago() {

        ItemCombo itemPrestamo =
                (ItemCombo)
                        cmbPrestamo
                                .getSelectedItem();

        if (itemPrestamo == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un préstamo "
                            + "activo o vencido.",
                    "Préstamo obligatorio",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Prestamo prestamoSeleccionado =
                prestamoDAO.buscarPorId(
                        itemPrestamo.getId()
                );

        if (prestamoSeleccionado == null) {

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
                        prestamoSeleccionado
                                .getEstado()
                )
                        ||
                        "VENCIDO".equalsIgnoreCase(
                                prestamoSeleccionado
                                        .getEstado()
                        );

        if (!estadoPermitido) {

            JOptionPane.showMessageDialog(
                    this,
                    "El préstamo ya no puede "
                            + "recibir pagos.\n"
                            + "Estado actual: "
                            + prestamoSeleccionado
                            .getEstado(),
                    "Pago no permitido",
                    JOptionPane.WARNING_MESSAGE
            );

            cargarHistorialPagos(
                    itemPrestamo.getId()
            );

            cargarPrestamosActivos();

            limpiarFormulario();

            return;
        }

        if (
                txtNumeroRecibo
                        .getText()
                        .isBlank()
        ) {

            cargarSiguienteNumeroRecibo();
        }

        if (
                txtNumeroRecibo
                        .getText()
                        .isBlank()
                        || txtMontoPago
                        .getText()
                        .isBlank()
                        || txtFechaPago
                        .getText()
                        .isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Número de recibo, fecha "
                            + "y monto son obligatorios.",
                    "Campos obligatorios",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        calcularPago();

        if (
                txtSaldoRestante
                        .getText()
                        .isBlank()
                        || txtTipoPago
                        .getText()
                        .isBlank()
        ) {

            return;
        }

        double montoPago;
        double interesPendiente;
        double saldoAnterior;
        LocalDate fechaPago;

        try {

            saldoAnterior =
                    Double.parseDouble(
                            txtSaldoActual
                                    .getText()
                                    .trim()
                    );

            montoPago =
                    Double.parseDouble(
                            txtMontoPago
                                    .getText()
                                    .trim()
                    );

            interesPendiente =
                    Double.parseDouble(
                            txtInteresPrestamo
                                    .getText()
                                    .trim()
                    );

            fechaPago =
                    LocalDate.parse(
                            txtFechaPago
                                    .getText()
                                    .trim()
                    );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Revise el monto y la fecha.\n"
                            + "La fecha debe usar AAAA-MM-DD.",
                    "Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // =================================================
        // SOLO INTERÉS = RENOVACIÓN
        // =================================================

        if (
                interesPendiente > 0
                        && Math.abs(
                        montoPago
                                - interesPendiente
                ) < 0.01
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "El monto ingresado corresponde "
                            + "únicamente al interés pendiente.\n\n"
                            + "Si el cliente desea pagar "
                            + "solo el interés, debe realizar "
                            + "una renovación del contrato.\n\n"
                            + "Use la opción:\n"
                            + "OPERACIONES → RENOVACIONES",
                    "Renovar contrato",
                    JOptionPane.INFORMATION_MESSAGE
            );

            txtMontoPago.requestFocus();

            return;
        }

        Pago pago =
                new Pago();

        pago.setIdPrestamo(
                itemPrestamo.getId()
        );

        pago.setNumeroRecibo(
                txtNumeroRecibo
                        .getText()
                        .trim()
        );

        pago.setFechaPago(
                fechaPago
        );

        pago.setMontoPago(
                montoPago
        );

        pago.setSaldoRestante(
                Double.parseDouble(
                        txtSaldoRestante
                                .getText()
                )
        );

        pago.setTipoPago(
                txtTipoPago
                        .getText()
        );

        String observaciones =
                txtObservaciones
                        .getText()
                        .trim();

        pago.setObservaciones(
                observaciones.isBlank()
                        ? null
                        : observaciones
        );

        pago.setFechaRegistro(
                LocalDate.now()
        );

        // =================================================
        // CONTRATO VENCIDO: CANCELACIÓN TOTAL SIN RENOVACIÓN
        // =================================================

        boolean esVencido =
                "VENCIDO".equalsIgnoreCase(
                        prestamoSeleccionado.getEstado()
                );

        if (esVencido) {

            if (Math.abs(montoPago - saldoAnterior) >= 0.01) {

                JOptionPane.showMessageDialog(
                        this,
                        "El contrato se encuentra VENCIDO.\n\n"
                                + "Para cancelar sin realizar una renovación,\n"
                                + "debe ingresar el PAGO TOTAL exacto: Bs. "
                                + saldoAnterior,
                        "Pago total requerido",
                        JOptionPane.WARNING_MESSAGE
                );

                txtMontoPago.setText(
                        String.valueOf(saldoAnterior)
                );

                txtMontoPago.requestFocus();

                return;
            }

            if (observaciones.isBlank()) {

                String motivo = JOptionPane.showInputDialog(
                        this,
                        "El contrato está VENCIDO y se liquidará sin renovación.\n"
                                + "Ingrese el motivo (ej. Oficina cerrada en fecha de vencimiento):",
                        "Motivo obligatorio",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (motivo == null || motivo.trim().isBlank()) {
                    return;
                }

                observaciones = motivo.trim();

                txtObservaciones.setText(observaciones);

                pago.setObservaciones(observaciones);
            }
        }

        // =================================================
        // CONFIRMAR
        // =================================================

        String tituloConfirmacion =
                esVencido
                        ? "Confirmar cancelación total sin renovación"
                        : "Confirmar pago";

        String mensajeConfirmacion =
                esVencido
                        ? "¿Registrar la CANCELACIÓN TOTAL de Bs. "
                        + montoPago
                        + " para el contrato VENCIDO sin generar renovación?\n\nMotivo: "
                        + observaciones
                        : "¿Registrar el pago de Bs. "
                        + montoPago
                        + "?";

        int respuesta =
                JOptionPane.showConfirmDialog(
                        this,
                        mensajeConfirmacion,
                        tituloConfirmacion,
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
                prestamoServicio
                        .registrarPago(
                                pago,
                                usuarioAutenticado
                                        .getIdUsuario()
                        );

        if (resultado) {

            boolean reciboGenerado =
                    generarReciboPago(
                            pago,
                            itemPrestamo.getId(),
                            saldoAnterior
                    );

            if (reciboGenerado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Pago registrado correctamente.\n"
                                + "Recibo generado correctamente.\n\n"
                                + "Tipo: "
                                + pago.getTipoPago()
                                + "\nAplicado a interés: Bs. "
                                + pago.getMontoInteres()
                                + "\nAplicado a capital: Bs. "
                                + pago.getMontoCapital()
                                + "\nSaldo restante: Bs. "
                                + pago.getSaldoRestante(),
                        "Pago registrado",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Pago registrado correctamente,\n"
                                + "pero no se pudo generar "
                                + "el recibo PDF.",
                        "Pago registrado",
                        JOptionPane.WARNING_MESSAGE
                );
            }

            cargarPrestamosActivos();

            limpiarFormulario();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el pago.\n"
                            + "Verifique que el préstamo "
                            + "esté ACTIVO o VENCIDO "
                            + "y que el monto sea correcto.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            cargarPrestamosActivos();

            cargarSaldoPrestamo();
        }
    }

    // =====================================================
    // GENERAR RECIBO
    // =====================================================

    private boolean generarReciboPago(
            Pago pago,
            int idPrestamo,
            double saldoAnterior
    ) {

        try {

            Prestamo prestamo =
                    prestamoDAO
                            .buscarPorId(
                                    idPrestamo
                            );

            if (prestamo == null) {

                return false;
            }

            Cliente cliente =
                    clienteDAO
                            .buscarPorId(
                                    prestamo
                                            .getIdCliente()
                            );

            if (cliente == null) {

                return false;
            }

            File carpeta =
                    new File(
                            "reportes/recibos"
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
                    pago.getNumeroRecibo()
                            + ".pdf";

            String rutaArchivo =
                    new File(
                            carpeta,
                            nombreArchivo
                    ).getPath();

            return generadorReciboPago
                    .generar(
                            pago,
                            prestamo,
                            cliente,
                            usuarioAutenticado,
                            saldoAnterior,
                            rutaArchivo
                    );

        } catch (Exception e) {

            System.out.println(
                    "Ocurrió un error al generar "
                            + "el recibo PDF."
            );

            e.printStackTrace();

            return false;
        }
    }

    // =====================================================
    // SIGUIENTE RECIBO
    // =====================================================

    private void cargarSiguienteNumeroRecibo() {

        String numeroRecibo =
                pagoDAO
                        .generarSiguienteNumeroRecibo();

        if (
                numeroRecibo != null
                        && !numeroRecibo.isBlank()
        ) {

            txtNumeroRecibo.setText(
                    numeroRecibo
            );

        } else {

            txtNumeroRecibo.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo generar "
                            + "automáticamente "
                            + "el número de recibo.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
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