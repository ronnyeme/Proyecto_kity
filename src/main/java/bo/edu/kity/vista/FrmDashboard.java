package bo.edu.kity.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.DecimalFormat;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import bo.edu.kity.dao.DashboardDAO;

public class FrmDashboard extends JInternalFrame {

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

    // =====================================================
    // COLORES DE TARJETAS
    // =====================================================

    private static final Color VERDE_FONDO =
            new Color(224, 242, 230);

    private static final Color VERDE_TEXTO =
            new Color(30, 110, 65);

    private static final Color AMARILLO_FONDO =
            new Color(255, 244, 204);

    private static final Color AMARILLO_TEXTO =
            new Color(150, 105, 0);

    private static final Color ROJO_FONDO =
            new Color(252, 225, 228);

    private static final Color ROJO_TEXTO =
            new Color(160, 45, 55);

    private static final Color AZUL_FONDO =
            new Color(225, 235, 248);

    private static final Color AZUL_TEXTO =
            new Color(50, 85, 140);

    // =====================================================
    // DAO
    // =====================================================

    private final DashboardDAO dashboardDAO;

    // =====================================================
    // LABELS DE INDICADORES
    // =====================================================

    private final JLabel lblPrestamosActivos;
    private final JLabel lblPrestamosVencidos;
    private final JLabel lblCapitalPendiente;
    private final JLabel lblInteresPendiente;

    private final JLabel lblGarantiasEmpenadas;
    private final JLabel lblGarantiasLiberadas;
    private final JLabel lblClientesActivos;
    private final JLabel lblPagosHoy;

    private final JLabel lblMontoCobradoHoy;
    private final JLabel lblTotalPrestamos;

    // =====================================================
    // BOTÓN
    // =====================================================

    private final JButton btnActualizar;

    // =====================================================
    // FORMATO
    // =====================================================

    private final DecimalFormat formatoDinero =
            new DecimalFormat("#,##0.00");

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmDashboard() {

        super(
                "Dashboard General",
                true,
                true,
                true,
                true
        );

        dashboardDAO =
                new DashboardDAO();

        setSize(
                1100,
                700
        );

        setMinimumSize(
                new Dimension(
                        900,
                        580
                )
        );

        // =================================================
        // LABELS
        // =================================================

        lblPrestamosActivos =
                crearValorTarjeta();

        lblPrestamosVencidos =
                crearValorTarjeta();

        lblCapitalPendiente =
                crearValorTarjeta();

        lblInteresPendiente =
                crearValorTarjeta();

        lblGarantiasEmpenadas =
                crearValorTarjeta();

        lblGarantiasLiberadas =
                crearValorTarjeta();

        lblClientesActivos =
                crearValorTarjeta();

        lblPagosHoy =
                crearValorTarjeta();

        lblMontoCobradoHoy =
                crearValorTarjeta();

        lblTotalPrestamos =
                crearValorTarjeta();

        // =================================================
        // BOTÓN
        // =================================================

        btnActualizar =
                new JButton(
                        "Actualizar datos"
                );

        btnActualizar.setPreferredSize(
                new Dimension(
                        150,
                        34
                )
        );

        btnActualizar.setFocusPainted(
                false
        );

        btnActualizar.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        construirInterfaz();

        configurarEventos();

        cargarDatos();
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
        // CONTENIDO
        // =================================================

        JPanel panelContenido =
                new JPanel();

        panelContenido.setLayout(
                new javax.swing.BoxLayout(
                        panelContenido,
                        javax.swing.BoxLayout.Y_AXIS
                )
        );

        panelContenido.setOpaque(
                false
        );

        // =================================================
        // BLOQUE FINANCIERO
        // =================================================

        panelContenido.add(
                crearTituloSeccion(
                        "Resumen financiero"
                )
        );

        panelContenido.add(
                javax.swing.Box.createVerticalStrut(
                        8
                )
        );

        JPanel panelFinanciero =
                new JPanel(
                        new GridLayout(
                                2,
                                2,
                                12,
                                12
                        )
                );

        panelFinanciero.setOpaque(
                false
        );

        panelFinanciero.add(
                crearTarjeta(
                        "Préstamos activos",
                        lblPrestamosActivos,
                        VERDE_FONDO,
                        VERDE_TEXTO,
                        "Operaciones vigentes con saldo pendiente."
                )
        );

        panelFinanciero.add(
                crearTarjeta(
                        "Préstamos vencidos",
                        lblPrestamosVencidos,
                        ROJO_FONDO,
                        ROJO_TEXTO,
                        "Préstamos cuya fecha de vencimiento ya fue superada."
                )
        );

        panelFinanciero.add(
                crearTarjeta(
                        "Capital pendiente",
                        lblCapitalPendiente,
                        AMARILLO_FONDO,
                        AMARILLO_TEXTO,
                        "Capital total pendiente de recuperación."
                )
        );

        panelFinanciero.add(
                crearTarjeta(
                        "Interés pendiente",
                        lblInteresPendiente,
                        AMARILLO_FONDO,
                        AMARILLO_TEXTO,
                        "Interés total pendiente de cobro."
                )
        );

        panelContenido.add(
                panelFinanciero
        );

        panelContenido.add(
                javax.swing.Box.createVerticalStrut(
                        18
                )
        );

        // =================================================
        // BLOQUE OPERATIVO
        // =================================================

        panelContenido.add(
                crearTituloSeccion(
                        "Resumen operativo"
                )
        );

        panelContenido.add(
                javax.swing.Box.createVerticalStrut(
                        8
                )
        );

        JPanel panelOperativo =
                new JPanel(
                        new GridLayout(
                                2,
                                3,
                                12,
                                12
                        )
                );

        panelOperativo.setOpaque(
                false
        );

        panelOperativo.add(
                crearTarjeta(
                        "Garantías empeñadas",
                        lblGarantiasEmpenadas,
                        AMARILLO_FONDO,
                        AMARILLO_TEXTO,
                        "Garantías actualmente asociadas a préstamos."
                )
        );

        panelOperativo.add(
                crearTarjeta(
                        "Garantías liberadas",
                        lblGarantiasLiberadas,
                        AZUL_FONDO,
                        AZUL_TEXTO,
                        "Garantías liberadas luego de cancelar préstamos."
                )
        );

        panelOperativo.add(
                crearTarjeta(
                        "Clientes activos",
                        lblClientesActivos,
                        VERDE_FONDO,
                        VERDE_TEXTO,
                        "Clientes habilitados actualmente."
                )
        );

        panelOperativo.add(
                crearTarjeta(
                        "Pagos registrados hoy",
                        lblPagosHoy,
                        AZUL_FONDO,
                        AZUL_TEXTO,
                        "Cantidad de pagos registrados en la fecha actual."
                )
        );

        panelOperativo.add(
                crearTarjeta(
                        "Monto cobrado hoy",
                        lblMontoCobradoHoy,
                        VERDE_FONDO,
                        VERDE_TEXTO,
                        "Total cobrado durante la fecha actual."
                )
        );

        panelOperativo.add(
                crearTarjeta(
                        "Préstamos registrados",
                        lblTotalPrestamos,
                        AZUL_FONDO,
                        AZUL_TEXTO,
                        "Cantidad total de préstamos registrados."
                )
        );

        panelContenido.add(
                panelOperativo
        );

        panelContenido.add(
                javax.swing.Box.createVerticalStrut(
                        18
                )
        );

        // =================================================
        // MENSAJE FINAL
        // =================================================

        JPanel panelInfo =
                new JPanel(
                        new BorderLayout()
                );

        panelInfo.setBackground(
                COLOR_PANEL
        );

        panelInfo.setBorder(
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

        JLabel lblInfo =
                new JLabel(
                        "Los indicadores mostrados se obtienen directamente de los registros actuales de la base de datos."
                );

        lblInfo.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        lblInfo.setForeground(
                COLOR_SUBTITULO
        );

        panelInfo.add(
                lblInfo,
                BorderLayout.CENTER
        );

        panelContenido.add(
                panelInfo
        );

        // =================================================
        // SCROLL
        // =================================================

        JScrollPane scroll =
                new JScrollPane(
                        panelContenido
                );

        scroll.setBorder(
                null
        );

        scroll.getViewport()
                .setBackground(
                        COLOR_FONDO
                );

        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        scroll.getVerticalScrollBar()
                .setUnitIncrement(
                        16
                );

        panelPrincipal.add(
                scroll,
                BorderLayout.CENTER
        );

        setContentPane(
                panelPrincipal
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

        JPanel panelTexto =
                new JPanel();

        panelTexto.setLayout(
                new javax.swing.BoxLayout(
                        panelTexto,
                        javax.swing.BoxLayout.Y_AXIS
                )
        );

        panelTexto.setOpaque(
                false
        );

        JLabel lblTitulo =
                new JLabel(
                        "DASHBOARD GENERAL"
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

        JLabel lblSubtitulo =
                new JLabel(
                        "Resumen financiero y operativo del Sistema KITY"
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

        panelTexto.add(
                lblTitulo
        );

        panelTexto.add(
                javax.swing.Box.createVerticalStrut(
                        3
                )
        );

        panelTexto.add(
                lblSubtitulo
        );

        panel.add(
                panelTexto,
                BorderLayout.WEST
        );

        panel.add(
                btnActualizar,
                BorderLayout.EAST
        );

        return panel;
    }

    // =====================================================
    // TARJETA
    // =====================================================

    private JPanel crearTarjeta(
            String titulo,
            JLabel valor,
            Color fondo,
            Color texto,
            String descripcion
    ) {

        JPanel tarjeta =
                new JPanel(
                        new BorderLayout(
                                5,
                                5
                        )
                );

        tarjeta.setBackground(
                fondo
        );

        tarjeta.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        new EmptyBorder(
                                14,
                                16,
                                14,
                                16
                        )
                )
        );

        JLabel lblTitulo =
                new JLabel(
                        titulo
                );

        lblTitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        13
                )
        );

        lblTitulo.setForeground(
                COLOR_TITULO
        );

        valor.setForeground(
                texto
        );

        JLabel lblDescripcion =
                new JLabel(
                        "<html>"
                                + descripcion
                                + "</html>"
                );

        lblDescripcion.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        11
                )
        );

        lblDescripcion.setForeground(
                COLOR_SUBTITULO
        );

        tarjeta.add(
                lblTitulo,
                BorderLayout.NORTH
        );

        tarjeta.add(
                valor,
                BorderLayout.CENTER
        );

        tarjeta.add(
                lblDescripcion,
                BorderLayout.SOUTH
        );

        tarjeta.setPreferredSize(
                new Dimension(
                        250,
                        125
                )
        );

        return tarjeta;
    }

    // =====================================================
    // VALOR DE TARJETA
    // =====================================================

    private JLabel crearValorTarjeta() {

        JLabel label =
                new JLabel(
                        "0",
                        SwingConstants.CENTER
                );

        label.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        26
                )
        );

        return label;
    }

    // =====================================================
    // TÍTULO DE SECCIÓN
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
                        15
                )
        );

        label.setForeground(
                COLOR_TITULO
        );

        label.setBorder(
                new EmptyBorder(
                        0,
                        2,
                        0,
                        0
                )
        );

        return label;
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {

        btnActualizar.addActionListener(
                e -> cargarDatos()
        );
    }

    // =====================================================
    // CARGAR DATOS
    // =====================================================

    private void cargarDatos() {

        int prestamosActivos =
                dashboardDAO
                        .contarPrestamosActivos();

        int prestamosVencidos =
                dashboardDAO
                        .contarPrestamosVencidos();

        double capitalPendiente =
                dashboardDAO
                        .obtenerCapitalPendiente();

        double interesPendiente =
                dashboardDAO
                        .obtenerInteresPendiente();

        int garantiasEmpenadas =
                dashboardDAO
                        .contarGarantiasEmpenadas();

        int garantiasLiberadas =
                dashboardDAO
                        .contarGarantiasLiberadas();

        int clientesActivos =
                dashboardDAO
                        .contarClientesActivos();

        int pagosHoy =
                dashboardDAO
                        .contarPagosHoy();

        double montoCobradoHoy =
                dashboardDAO
                        .obtenerMontoCobradoHoy();

        int totalPrestamos =
                dashboardDAO
                        .contarPrestamosTotales();

        // =================================================
        // MOSTRAR
        // =================================================

        lblPrestamosActivos.setText(
                String.valueOf(
                        prestamosActivos
                )
        );

        lblPrestamosVencidos.setText(
                String.valueOf(
                        prestamosVencidos
                )
        );

        lblCapitalPendiente.setText(
                "Bs. "
                        + formatoDinero.format(
                                capitalPendiente
                        )
        );

        lblInteresPendiente.setText(
                "Bs. "
                        + formatoDinero.format(
                                interesPendiente
                        )
        );

        lblGarantiasEmpenadas.setText(
                String.valueOf(
                        garantiasEmpenadas
                )
        );

        lblGarantiasLiberadas.setText(
                String.valueOf(
                        garantiasLiberadas
                )
        );

        lblClientesActivos.setText(
                String.valueOf(
                        clientesActivos
                )
        );

        lblPagosHoy.setText(
                String.valueOf(
                        pagosHoy
                )
        );

        lblMontoCobradoHoy.setText(
                "Bs. "
                        + formatoDinero.format(
                                montoCobradoHoy
                        )
        );

        lblTotalPrestamos.setText(
                String.valueOf(
                        totalPrestamos
                )
        );
    }
}