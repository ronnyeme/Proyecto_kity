package bo.edu.kity.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
import bo.edu.kity.dao.ReporteDAO;
import bo.edu.kity.modelo.Cliente;
import bo.edu.kity.modelo.ItemCombo;
import bo.edu.kity.reporte.GeneradorReportePDF;

public class FrmReportes extends JInternalFrame {

    // =====================================================
    // COLORES
    // =====================================================

    private static final Color COLOR_FONDO =
            new Color(
                    245,
                    247,
                    250
            );

    private static final Color COLOR_PANEL =
            Color.WHITE;

    private static final Color COLOR_TITULO =
            new Color(
                    35,
                    45,
                    65
            );

    private static final Color COLOR_SUBTITULO =
            new Color(
                    90,
                    100,
                    115
            );

    private static final Color COLOR_BORDE =
            new Color(
                    215,
                    220,
                    228
            );

    private static final Color COLOR_INFO =
            new Color(
                    235,
                    242,
                    250
            );

    // =====================================================
    // TIPOS DE REPORTE
    // =====================================================

    private static final String REP_PRESTAMOS =
            "Préstamos por estado";

    private static final String REP_PAGOS =
            "Pagos por rango de fechas";

    private static final String REP_CLIENTE =
            "Historial de préstamos por cliente";

    private static final String REP_GARANTIAS =
            "Garantías por estado";

    private static final String REP_RESUMEN =
            "Resumen financiero general";

    // =====================================================
    // COMPONENTES
    // =====================================================

    private final JComboBox<String> cmbTipoReporte;

    private final JComboBox<String> cmbEstado;

    private final JComboBox<ItemCombo> cmbCliente;

    private final JTextField txtFechaInicio;

    private final JTextField txtFechaFin;

    // =====================================================
    // LABELS DE FILTROS
    // =====================================================

    private final JLabel lblEstado;

    private final JLabel lblCliente;

    private final JLabel lblFechaInicio;

    private final JLabel lblFechaFin;

    // =====================================================
    // BOTONES
    // =====================================================

    private final JButton btnConsultar;

    private final JButton btnLimpiar;
    private final JButton btnGenerarPDF;

private final GeneradorReportePDF generadorReportePDF;

    // =====================================================
    // TABLA
    // =====================================================

    private final JTable tablaReportes;

    private final DefaultTableModel modeloTabla;

    // =====================================================
    // DAO
    // =====================================================

    private final ReporteDAO reporteDAO;

    private final ClienteDAO clienteDAO;

    private final PrestamoDAO prestamoDAO;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmReportes() {

        super(
                "Reportes del Sistema",
                true,
                true,
                true,
                true
        );
        generadorReportePDF =
        new GeneradorReportePDF();

btnGenerarPDF =
        new JButton(
                "Generar PDF"
        );

configurarBoton(
        btnGenerarPDF
);

        reporteDAO =
                new ReporteDAO();

        clienteDAO =
                new ClienteDAO();

        prestamoDAO =
                new PrestamoDAO();

        setSize(
                1150,
                720
        );

        setMinimumSize(
                new Dimension(
                        950,
                        600
                )
        );

        // =================================================
        // COMBOS
        // =================================================

        cmbTipoReporte =
                new JComboBox<>(
                        new String[]{
                                REP_PRESTAMOS,
                                REP_PAGOS,
                                REP_CLIENTE,
                                REP_GARANTIAS,
                                REP_RESUMEN
                        }
                );

        cmbEstado =
                new JComboBox<>();

        cmbCliente =
                new JComboBox<>();

        // =================================================
        // FECHAS
        // =================================================

        txtFechaInicio =
                new JTextField(
                        12
                );

        txtFechaFin =
                new JTextField(
                        12
                );

        LocalDate hoy =
                LocalDate.now();

        txtFechaInicio.setText(
                hoy.withDayOfMonth(
                        1
                ).toString()
        );

        txtFechaFin.setText(
                hoy.toString()
        );

        // =================================================
        // LABELS
        // =================================================

        lblEstado =
                crearLabel(
                        "Estado:"
                );

        lblCliente =
                crearLabel(
                        "Cliente:"
                );

        lblFechaInicio =
                crearLabel(
                        "Desde:"
                );

        lblFechaFin =
                crearLabel(
                        "Hasta:"
                );

        // =================================================
        // BOTONES
        // =================================================

        btnConsultar =
                new JButton(
                        "Consultar"
                );

        btnLimpiar =
                new JButton(
                        "Limpiar"
                );

        configurarBoton(
                btnConsultar
        );

        configurarBoton(
                btnLimpiar
        );

        // =================================================
        // TABLA
        // =================================================

        modeloTabla =
                new DefaultTableModel() {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };

        tablaReportes =
                new JTable(
                        modeloTabla
                );

        tablaReportes.setSelectionMode(
                ListSelectionModel
                        .SINGLE_SELECTION
        );

        tablaReportes.setAutoCreateRowSorter(
                true
        );

        configurarTabla();

        construirInterfaz();

        configurarEventos();

        cargarClientes();

        configurarFiltros();

        consultarReporte();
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

        panelPrincipal.add(
                crearPanelEncabezado(),
                BorderLayout.NORTH
        );

        // =================================================
        // CENTRO
        // =================================================

        JPanel panelCentro =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        panelCentro.setOpaque(
                false
        );

        panelCentro.add(
                crearPanelFiltros(),
                BorderLayout.NORTH
        );

        // =================================================
        // TABLA
        // =================================================

        JScrollPane scrollTabla =
                new JScrollPane(
                        tablaReportes
                );

        scrollTabla.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        " Resultados del reporte "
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

        // =================================================
        // INFORMACIÓN
        // =================================================

        JPanel panelInformacion =
                new JPanel(
                        new BorderLayout()
                );

        panelInformacion.setBackground(
                COLOR_INFO
        );

        panelInformacion.setBorder(
                new EmptyBorder(
                        8,
                        12,
                        8,
                        12
                )
        );

        JLabel lblInformacion =
                new JLabel(
                        "Los reportes se generan "
                                + "a partir de los datos "
                                + "actualmente registrados "
                                + "en la base de datos."
                );

        lblInformacion.setForeground(
                COLOR_SUBTITULO
        );

        lblInformacion.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        panelInformacion.add(
                lblInformacion,
                BorderLayout.WEST
        );

        panelCentro.add(
                panelInformacion,
                BorderLayout.SOUTH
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
                                14,
                                18,
                                14,
                                18
                        )
                )
        );

        JPanel textos =
                new JPanel();

        textos.setLayout(
                new javax.swing.BoxLayout(
                        textos,
                        javax.swing.BoxLayout.Y_AXIS
                )
        );

        textos.setOpaque(
                false
        );

        JLabel titulo =
                new JLabel(
                        "CENTRO DE REPORTES"
                );

        titulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        20
                )
        );

        titulo.setForeground(
                COLOR_TITULO
        );

        JLabel subtitulo =
                new JLabel(
                        "Consulta y análisis "
                                + "de la información "
                                + "operativa y financiera "
                                + "del Sistema KITY"
                );

        subtitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        subtitulo.setForeground(
                COLOR_SUBTITULO
        );

        textos.add(
                titulo
        );

        textos.add(
                subtitulo
        );

        panel.add(
                textos,
                BorderLayout.WEST
        );

        return panel;
    }

    // =====================================================
    // FILTROS
    // =====================================================

    private JPanel crearPanelFiltros() {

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
                                10,
                                12,
                                10,
                                12
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        5,
                        6,
                        5,
                        6
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        // TIPO
        gbc.gridx = 0;
        gbc.gridy = 0;

        panel.add(
                crearLabel(
                        "Tipo de reporte:"
                ),
                gbc
        );

        gbc.gridx = 1;

        cmbTipoReporte.setPreferredSize(
                new Dimension(
                        250,
                        30
                )
        );

        panel.add(
                cmbTipoReporte,
                gbc
        );

        // ESTADO
        gbc.gridx = 2;

        panel.add(
                lblEstado,
                gbc
        );

        gbc.gridx = 3;

        cmbEstado.setPreferredSize(
                new Dimension(
                        160,
                        30
                )
        );

        panel.add(
                cmbEstado,
                gbc
        );

        // CLIENTE
        gbc.gridx = 0;
        gbc.gridy = 1;

        panel.add(
                lblCliente,
                gbc
        );

        gbc.gridx = 1;

        cmbCliente.setPreferredSize(
                new Dimension(
                        250,
                        30
                )
        );

        panel.add(
                cmbCliente,
                gbc
        );

        // DESDE
        gbc.gridx = 2;

        panel.add(
                lblFechaInicio,
                gbc
        );

        gbc.gridx = 3;

        panel.add(
                txtFechaInicio,
                gbc
        );

        // HASTA
        gbc.gridx = 4;

        panel.add(
                lblFechaFin,
                gbc
        );

        gbc.gridx = 5;

        panel.add(
                txtFechaFin,
                gbc
        );

        // BOTONES
        JPanel botones =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                8,
                                0
                        )
                );

        botones.setOpaque(
                false
        );

        botones.add(
        btnConsultar
);

botones.add(
        btnGenerarPDF
);

botones.add(
        btnLimpiar
);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 6;

        panel.add(
                botones,
                gbc
        );

        return panel;
    }

    // =====================================================
    // CONFIGURAR TABLA
    // =====================================================

    private void configurarTabla() {

        tablaReportes.setRowHeight(
                30
        );

        tablaReportes.setFillsViewportHeight(
                true
        );

        tablaReportes.setShowVerticalLines(
                false
        );

        tablaReportes.setShowHorizontalLines(
                true
        );

        tablaReportes.setGridColor(
                new Color(
                        225,
                        228,
                        233
                )
        );

        JTableHeader header =
                tablaReportes
                        .getTableHeader();

        header.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        header.setPreferredSize(
                new Dimension(
                        header
                                .getPreferredSize()
                                .width,
                        32
                )
        );
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {

        cmbTipoReporte.addActionListener(
                e -> {

                    configurarFiltros();

                    limpiarTabla();
                }
        );

        btnConsultar.addActionListener(
                e -> consultarReporte()
        );

        btnLimpiar.addActionListener(
                e -> limpiarFiltros()
        );
        btnGenerarPDF.addActionListener(
        e -> generarPDF()
);
    }

    // =====================================================
    // CONFIGURAR FILTROS SEGÚN REPORTE
    // =====================================================

    private void configurarFiltros() {

        String tipo =
                (String)
                        cmbTipoReporte
                                .getSelectedItem();

        boolean usarEstado =
                REP_PRESTAMOS.equals(
                        tipo
                )
                ||
                REP_GARANTIAS.equals(
                        tipo
                );

        boolean usarCliente =
                REP_CLIENTE.equals(
                        tipo
                );

        boolean usarFechas =
                REP_PAGOS.equals(
                        tipo
                );

        lblEstado.setVisible(
                usarEstado
        );

        cmbEstado.setVisible(
                usarEstado
        );

        lblCliente.setVisible(
                usarCliente
        );

        cmbCliente.setVisible(
                usarCliente
        );

        lblFechaInicio.setVisible(
                usarFechas
        );

        txtFechaInicio.setVisible(
                usarFechas
        );

        lblFechaFin.setVisible(
                usarFechas
        );

        txtFechaFin.setVisible(
                usarFechas
        );

        if (
                REP_PRESTAMOS.equals(
                        tipo
                )
        ) {

            cmbEstado.removeAllItems();

            cmbEstado.addItem(
                    "ACTIVO"
            );

            cmbEstado.addItem(
                    "VENCIDO"
            );

            cmbEstado.addItem(
                    "CANCELADO"
            );

        } else if (
                REP_GARANTIAS.equals(
                        tipo
                )
        ) {

            cmbEstado.removeAllItems();

            cmbEstado.addItem(
                    "DISPONIBLE"
            );

            cmbEstado.addItem(
                    "EMPEÑADA"
            );

            cmbEstado.addItem(
                    "LIBERADA"
            );

            cmbEstado.addItem(
                    "VENDIDA"
            );
        }
    }

    // =====================================================
    // CLIENTES
    // =====================================================

    private void cargarClientes() {

        cmbCliente.removeAllItems();

        List<Cliente> clientes =
                clienteDAO.listar();

        for (
                int i = clientes.size() - 1;
                i >= 0;
                i--
        ) {

            Cliente cliente =
                    clientes.get(i);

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

    // =====================================================
    // CONSULTAR
    // =====================================================

    private void consultarReporte() {

        String tipo =
                (String)
                        cmbTipoReporte
                                .getSelectedItem();

        if (
                tipo == null
        ) {

            return;
        }

        /*
         * Actualizamos ACTIVO/VENCIDO
         * antes de generar los reportes.
         */
        prestamoDAO
                .actualizarEstadosPorFecha();

        if (
                REP_PRESTAMOS.equals(
                        tipo
                )
        ) {

            consultarPrestamos();

        } else if (
                REP_PAGOS.equals(
                        tipo
                )
        ) {

            consultarPagos();

        } else if (
                REP_CLIENTE.equals(
                        tipo
                )
        ) {

            consultarCliente();

        } else if (
                REP_GARANTIAS.equals(
                        tipo
                )
        ) {

            consultarGarantias();

        } else if (
                REP_RESUMEN.equals(
                        tipo
                )
        ) {

            consultarResumen();
        }
    }

    // =====================================================
    // PRÉSTAMOS
    // =====================================================

    private void consultarPrestamos() {

        String estado =
                (String)
                        cmbEstado
                                .getSelectedItem();

        configurarColumnas(
                new String[]{
                        "Código",
                        "Cliente",
                        "CI",
                        "Monto",
                        "Tasa %",
                        "Capital pendiente",
                        "Interés pendiente",
                        "Fecha préstamo",
                        "Vencimiento",
                        "Estado"
                }
        );

        cargarFilas(
                reporteDAO
                        .listarPrestamosPorEstado(
                                estado
                        )
        );
    }

    // =====================================================
    // PAGOS
    // =====================================================

    private void consultarPagos() {

        LocalDate inicio;

        LocalDate fin;

        try {

            inicio =
                    LocalDate.parse(
                            txtFechaInicio
                                    .getText()
                                    .trim()
                    );

            fin =
                    LocalDate.parse(
                            txtFechaFin
                                    .getText()
                                    .trim()
                    );

        } catch (
                DateTimeParseException e
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Las fechas deben usar "
                            + "el formato AAAA-MM-DD.",
                    "Fecha incorrecta",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (
                inicio.isAfter(
                        fin
                )
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "La fecha inicial no puede "
                            + "ser posterior a la fecha final.",
                    "Rango incorrecto",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        configurarColumnas(
                new String[]{
                        "Recibo",
                        "Fecha",
                        "Préstamo",
                        "Cliente",
                        "Pago",
                        "Interés",
                        "Capital",
                        "Saldo restante",
                        "Tipo"
                }
        );

        cargarFilas(
                reporteDAO
                        .listarPagosPorRango(
                                inicio,
                                fin
                        )
        );
    }

    // =====================================================
    // HISTORIAL CLIENTE
    // =====================================================

    private void consultarCliente() {

        ItemCombo cliente =
                (ItemCombo)
                        cmbCliente
                                .getSelectedItem();

        if (
                cliente == null
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un cliente.",
                    "Cliente obligatorio",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        configurarColumnas(
                new String[]{
                        "Código",
                        "Monto",
                        "Tasa %",
                        "Plazo",
                        "Fecha préstamo",
                        "Vencimiento",
                        "Capital pendiente",
                        "Interés pendiente",
                        "Estado",
                        "Garantía"
                }
        );

        cargarFilas(
                reporteDAO
                        .listarPrestamosPorCliente(
                                cliente.getId()
                        )
        );
    }

    // =====================================================
    // GARANTÍAS
    // =====================================================

    private void consultarGarantias() {

        String estado =
                (String)
                        cmbEstado
                                .getSelectedItem();

        configurarColumnas(
                new String[]{
                        "Código",
                        "Tipo",
                        "Descripción",
                        "Marca",
                        "Modelo",
                        "Serie",
                        "Color",
                        "Valor",
                        "Estado",
                        "Fecha"
                }
        );

        cargarFilas(
                reporteDAO
                        .listarGarantiasPorEstado(
                                estado
                        )
        );
    }

    // =====================================================
    // RESUMEN
    // =====================================================

    private void consultarResumen() {

        configurarColumnas(
                new String[]{
                        "Préstamos",
                        "Activos",
                        "Vencidos",
                        "Cancelados",
                        "Capital prestado",
                        "Capital pendiente",
                        "Interés pendiente",
                        "Total cobrado",
                        "Intereses cobrados",
                        "Capital recuperado"
                }
        );

        cargarFilas(
                reporteDAO
                        .obtenerResumenFinanciero()
        );
    }

    // =====================================================
    // COLUMNAS
    // =====================================================

    private void configurarColumnas(
            String[] columnas
    ) {

        modeloTabla.setColumnIdentifiers(
                columnas
        );

        modeloTabla.setRowCount(
                0
        );

        DefaultTableCellRenderer centro =
                new DefaultTableCellRenderer();

        centro.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        for (
                int i = 0;
                i < tablaReportes
                        .getColumnCount();
                i++
        ) {

            tablaReportes
                    .getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(
                            centro
                    );
        }
    }

    // =====================================================
    // FILAS
    // =====================================================

    private void cargarFilas(
            List<Object[]> filas
    ) {

        modeloTabla.setRowCount(
                0
        );

        for (
                Object[] fila
                : filas
        ) {

            modeloTabla.addRow(
                    fila
            );
        }

        if (
                filas.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "No existen registros "
                            + "para los criterios seleccionados.",
                    "Sin resultados",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // =====================================================
    // LIMPIAR TABLA
    // =====================================================

    private void limpiarTabla() {

        modeloTabla.setRowCount(
                0
        );
    }

    // =====================================================
    // LIMPIAR FILTROS
    // =====================================================

    private void limpiarFiltros() {

        LocalDate hoy =
                LocalDate.now();

        txtFechaInicio.setText(
                hoy.withDayOfMonth(
                        1
                ).toString()
        );

        txtFechaFin.setText(
                hoy.toString()
        );

        if (
                cmbCliente.getItemCount()
                        > 0
        ) {

            cmbCliente.setSelectedIndex(
                    0
            );
        }

        configurarFiltros();

        consultarReporte();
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
                        Font.BOLD,
                        12
                )
        );

        label.setForeground(
                COLOR_TITULO
        );

        return label;
    }

    // =====================================================
    // BOTÓN
    // =====================================================

    private void configurarBoton(
            JButton boton
    ) {

        boton.setPreferredSize(
                new Dimension(
                        130,
                        33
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
// GENERAR PDF
// =====================================================

private void generarPDF() {

    if (
            tablaReportes.getColumnCount() == 0
            || tablaReportes.getRowCount() == 0
    ) {

        JOptionPane.showMessageDialog(
                this,
                "No existen datos para generar el reporte.\n"
                        + "Primero realice una consulta.",
                "Sin información",
                JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    String tipo =
            (String)
                    cmbTipoReporte
                            .getSelectedItem();

    if (
            tipo == null
    ) {

        return;
    }

    String descripcion =
            obtenerDescripcionReporte(
                    tipo
            );

    boolean generado =
            generadorReportePDF.generar(
                    tipo,
                    descripcion,
                    tablaReportes
            );

    if (generado) {

        JOptionPane.showMessageDialog(
                this,
                "Reporte generado correctamente.\n\n"
                        + "Se guardó una copia en:\n"
                        + "reportes/reportes_generales",
                "Reporte generado",
                JOptionPane.INFORMATION_MESSAGE
        );

    } else {

        JOptionPane.showMessageDialog(
                this,
                "No se pudo generar el reporte PDF.",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
// =====================================================
// DESCRIPCIÓN DEL REPORTE
// =====================================================

private String obtenerDescripcionReporte(
        String tipo
) {

    if (
            REP_PRESTAMOS.equals(
                    tipo
            )
    ) {

        String estado =
                (String)
                        cmbEstado
                                .getSelectedItem();

        return "Listado de préstamos con estado "
                + estado
                + ".";

    } else if (
            REP_PAGOS.equals(
                    tipo
            )
    ) {

        return "Pagos registrados entre "
                + txtFechaInicio.getText().trim()
                + " y "
                + txtFechaFin.getText().trim()
                + ".";

    } else if (
            REP_CLIENTE.equals(
                    tipo
            )
    ) {

        ItemCombo cliente =
                (ItemCombo)
                        cmbCliente
                                .getSelectedItem();

        if (
                cliente != null
        ) {

            return "Historial de préstamos correspondiente a "
                    + cliente.toString()
                    + ".";
        }

        return "Historial de préstamos por cliente.";

    } else if (
            REP_GARANTIAS.equals(
                    tipo
            )
    ) {

        String estado =
                (String)
                        cmbEstado
                                .getSelectedItem();

        return "Listado de garantías con estado "
                + estado
                + ".";

    } else if (
            REP_RESUMEN.equals(
                    tipo
            )
    ) {

        return "Resumen general de la situación "
                + "financiera y operativa del Sistema KITY.";
    }

    return "";
}
}