package bo.edu.kity.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.util.EstiloUI;

public class FrmPrincipal extends JFrame {

    // =====================================================
    // COLORES
    // =====================================================

    private static final Color COLOR_FONDO = EstiloUI.FONDO;
    private static final Color COLOR_MENU = EstiloUI.PRIMARIO_OSCURO;
    private static final Color COLOR_MENU_TEXTO = Color.WHITE;
    private static final Color COLOR_TITULO = EstiloUI.TEXTO_TITULO;
    private static final Color COLOR_SUBTITULO = EstiloUI.TEXTO_SUBTITULO;
    private static final Color COLOR_ESTADO = EstiloUI.PANEL;
    private static final Color COLOR_BORDE = EstiloUI.BORDE;
    private static final Color COLOR_CONECTADO = EstiloUI.EXITO;

    // =====================================================
    // DATOS GENERALES
    // =====================================================

    private final Usuario usuarioAutenticado;
    private final JDesktopPane escritorio;
    private JPanel panelInicio;

    // =====================================================
    // ITEMS DEL MENÚ
    // =====================================================

    private final JMenuItem itemDashboard;
    private final JMenuItem itemUsuarios;
    private final JMenuItem itemClientes;
    private final JMenuItem itemGarantias;
    private final JMenuItem itemPrestamos;
    private final JMenuItem itemPagos;
    private final JMenuItem itemRenovaciones;
    private final JMenuItem itemReportes;
    private final JMenuItem itemAuditoria;
    private final JMenuItem itemSalir;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmPrincipal(Usuario usuarioAutenticado) {

        this.usuarioAutenticado = usuarioAutenticado;

        // VENTANA
        setTitle("Sistema de Gestión de Préstamos KITY [" + usuarioAutenticado.getRol() + "]");

        // Ícono de la ventana (barra superior / barra de tareas)
        URL urlIcono = getClass().getResource("/assets/logo.png");
        if (urlIcono != null) {
            setIconImage(new ImageIcon(urlIcono).getImage());
        }

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 620));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ESCRITORIO
        escritorio = new JDesktopPane();
        escritorio.setBackground(COLOR_FONDO);
        escritorio.setLayout(null);

        // ITEMS DE MENÚ
        itemDashboard = crearItemMenu(
                "Dashboard general",
                "Visualizar el resumen financiero y operativo del sistema."
        );
        itemUsuarios = crearItemMenu(
                "Gestión de usuarios",
                "Registrar, actualizar, activar o inactivar usuarios del sistema."
        );
        itemClientes = crearItemMenu(
                "Gestión de clientes",
                "Registrar, consultar y administrar clientes."
        );
        itemGarantias = crearItemMenu(
                "Gestión de garantías",
                "Registrar y controlar garantías disponibles, empeñadas, liberadas o vendidas."
        );
        itemPrestamos = crearItemMenu(
                "Registrar y administrar préstamos",
                "Crear préstamos, consultar saldos y controlar vencimientos."
        );
        itemPagos = crearItemMenu(
                "Registrar pagos",
                "Registrar abonos o cancelaciones de préstamos y generar recibos."
        );
        itemRenovaciones = crearItemMenu(
                "Renovar contratos",
                "Registrar el pago de interés y extender el vencimiento del préstamo."
        );
        itemReportes = crearItemMenu(
                "Centro de reportes",
                "Consultar información financiera, préstamos, pagos, clientes y garantías."
        );
        itemAuditoria = crearItemMenu(
                "Historial de auditoría",
                "Consultar las acciones realizadas por los usuarios del sistema."
        );
        itemSalir = crearItemMenu(
                "Cerrar sesión",
                "Cerrar la sesión actual y regresar al inicio de sesión."
        );

        // PANEL CENTRAL / LOGO
        construirPanelInicio();

        // MENÚ SUPERIOR
        JMenuBar barraMenu = crearBarraMenu();
        configurarContenidoMenu(barraMenu);
        setJMenuBar(barraMenu);

        // BARRA DE ESTADO
        JPanel barraEstado = crearBarraEstado();

        // AGREGAR COMPONENTES
        add(escritorio, BorderLayout.CENTER);
        add(barraEstado, BorderLayout.SOUTH);

        // EVENTOS
        configurarEventos();

        // REPOSICIONAR PORTADA
        escritorio.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                reposicionarPanelInicio();
            }
        });

        SwingUtilities.invokeLater(this::reposicionarPanelInicio);

        // ABRIR DASHBOARD AUTOMÁTICAMENTE
        SwingUtilities.invokeLater(this::abrirFrmDashboard);
    }

    // =====================================================
    // PANEL INICIAL
    // =====================================================

    private void construirPanelInicio() {
        panelInicio = new JPanel();
        panelInicio.setLayout(new javax.swing.BoxLayout(panelInicio, javax.swing.BoxLayout.Y_AXIS));
        panelInicio.setOpaque(false);
        panelInicio.setSize(650, 430);

        JLabel lblLogo = crearLogo();
        lblLogo.setAlignmentX(CENTER_ALIGNMENT);

        panelInicio.add(Box.createVerticalGlue());
        panelInicio.add(lblLogo);
        panelInicio.add(Box.createVerticalStrut(18));

        JLabel lblTitulo = new JLabel("SISTEMA DE GESTIÓN DE PRÉSTAMOS KITY");
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        lblTitulo.setForeground(COLOR_TITULO);
        panelInicio.add(lblTitulo);
        panelInicio.add(Box.createVerticalStrut(8));

        JLabel lblDescripcion = new JLabel(
                "Administración de clientes, garantías, préstamos, pagos, renovaciones y reportes"
        );
        lblDescripcion.setAlignmentX(CENTER_ALIGNMENT);
        lblDescripcion.setHorizontalAlignment(SwingConstants.CENTER);
        lblDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblDescripcion.setForeground(COLOR_SUBTITULO);
        panelInicio.add(lblDescripcion);
        panelInicio.add(Box.createVerticalStrut(25));

        JLabel lblUsuario = new JLabel(
                "Bienvenido, " + usuarioAutenticado.obtenerNombreCompleto()
                        + " (" + usuarioAutenticado.getRol() + ")"
        );
        lblUsuario.setAlignmentX(CENTER_ALIGNMENT);
        lblUsuario.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblUsuario.setForeground(COLOR_TITULO);
        panelInicio.add(lblUsuario);
        panelInicio.add(Box.createVerticalStrut(7));

        JLabel lblAyuda = new JLabel("Seleccione una opción del menú superior para comenzar.");
        lblAyuda.setAlignmentX(CENTER_ALIGNMENT);
        lblAyuda.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblAyuda.setForeground(COLOR_SUBTITULO);
        panelInicio.add(lblAyuda);
        panelInicio.add(Box.createVerticalGlue());

        escritorio.add(panelInicio, JLayeredPane.DEFAULT_LAYER);
    }

    // =====================================================
    // LOGO
    // =====================================================

    private JLabel crearLogo() {
        JLabel lblLogo = new JLabel();
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        lblLogo.setPreferredSize(new Dimension(200, 170));

        URL urlLogo = getClass().getResource("/assets/logo.png");
        if (urlLogo != null) {
            ImageIcon iconoOriginal = new ImageIcon(urlLogo);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(190, 160, Image.SCALE_SMOOTH);
            lblLogo.setIcon(new ImageIcon(imagenEscalada));
        } else {
            lblLogo.setText("KITY");
            lblLogo.setFont(new Font("SansSerif", Font.BOLD, 48));
            lblLogo.setForeground(COLOR_TITULO);
        }

        return lblLogo;
    }

    // =====================================================
    // REPOSICIONAR PORTADA
    // =====================================================

    private void reposicionarPanelInicio() {
        if (panelInicio == null) {
            return;
        }
        int ancho = panelInicio.getWidth();
        int alto = panelInicio.getHeight();
        int x = Math.max(0, (escritorio.getWidth() - ancho) / 2);
        int y = Math.max(10, (escritorio.getHeight() - alto) / 2);
        panelInicio.setLocation(x, y);
    }

    // =====================================================
    // BARRA DE MENÚ
    // =====================================================

    private JMenuBar crearBarraMenu() {
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.setBackground(COLOR_MENU);
        barraMenu.setOpaque(true);
        barraMenu.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, EstiloUI.PRIMARIO));
        barraMenu.setPreferredSize(new Dimension(0, 44));
        return barraMenu;
    }

    // =====================================================
    // CONFIGURAR CONTENIDO DEL MENÚ (SEGÚN ROL)
    // =====================================================

    private void configurarContenidoMenu(JMenuBar barraMenu) {
        boolean esAdmin = usuarioAutenticado.esAdmin();

        // INICIO
        JMenu menuInicio = crearMenu("Inicio", "Acceso al panel general y resumen del sistema.");
        menuInicio.add(itemDashboard);

        // SISTEMA
        JMenu menuSistema = crearMenu("Sistema", "Opciones generales de la sesión.");
        menuSistema.add(itemSalir);

        // ADMINISTRACIÓN
        JMenu menuAdministracion = crearMenu("Administración", "Administrar usuarios, clientes y garantías.");
        if (esAdmin) {
            menuAdministracion.add(itemUsuarios);
            menuAdministracion.addSeparator();
        }
        menuAdministracion.add(itemClientes);
        menuAdministracion.add(itemGarantias);

        // OPERACIONES FINANCIERAS
        JMenu menuOperaciones = crearMenu("Operaciones financieras", "Gestión de préstamos, pagos y renovaciones.");
        menuOperaciones.add(itemPrestamos);
        menuOperaciones.addSeparator();
        menuOperaciones.add(itemPagos);
        menuOperaciones.add(itemRenovaciones);

        // AGREGAR MENÚS COMUNES
        barraMenu.add(menuInicio);
        barraMenu.add(menuSistema);
        barraMenu.add(menuAdministracion);
        barraMenu.add(menuOperaciones);

        // MENÚS EXCLUSIVOS DE ADMIN
        if (esAdmin) {
            JMenu menuReportes = crearMenu("Reportes", "Consultas, análisis e informes del sistema.");
            menuReportes.add(itemReportes);

            JMenu menuControl = crearMenu("Control y seguimiento", "Herramientas de supervisión y auditoría.");
            menuControl.add(itemAuditoria);

            barraMenu.add(menuReportes);
            barraMenu.add(menuControl);
        }

        barraMenu.add(Box.createHorizontalGlue());

        JLabel lblSistema = new JLabel(
                "KITY  •  " + usuarioAutenticado.getRol()
        );
        lblSistema.setForeground(new Color(226, 232, 240));
        lblSistema.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblSistema.setBorder(new EmptyBorder(0, 12, 0, 12));
        barraMenu.add(lblSistema);
    }

    // =====================================================
    // CREAR MENÚ
    // =====================================================

    private JMenu crearMenu(String texto, String tooltip) {
        JMenu menu = new JMenu(texto);
        menu.setToolTipText(tooltip);
        menu.setForeground(COLOR_MENU_TEXTO);
        menu.setFont(new Font("SansSerif", Font.BOLD, 13));
        menu.setBorder(new EmptyBorder(4, 10, 4, 10));
        return menu;
    }

    // =====================================================
    // CREAR ITEM
    // =====================================================

    private JMenuItem crearItemMenu(String texto, String descripcion) {
        JMenuItem item = new JMenuItem(texto);
        item.setToolTipText(descripcion);
        item.setFont(new Font("SansSerif", Font.PLAIN, 13));
        item.setPreferredSize(new Dimension(310, 30));
        return item;
    }

    // =====================================================
    // BARRA DE ESTADO
    // =====================================================

    private JPanel crearBarraEstado() {
        JPanel barraEstado = new JPanel(new BorderLayout());
        barraEstado.setBackground(COLOR_ESTADO);
        barraEstado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, COLOR_BORDE),
                new EmptyBorder(7, 12, 7, 12)
        ));

        JLabel lblUsuario = new JLabel(
                "Usuario: " + usuarioAutenticado.obtenerNombreCompleto()
                        + "   |   Rol: " + usuarioAutenticado.getRol()
        );
        lblUsuario.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblUsuario.setForeground(COLOR_TITULO);

        JLabel lblEstado = new JLabel("●  Sesión activa", SwingConstants.RIGHT);
        lblEstado.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblEstado.setForeground(COLOR_CONECTADO);

        barraEstado.add(lblUsuario, BorderLayout.WEST);
        barraEstado.add(lblEstado, BorderLayout.EAST);
        return barraEstado;
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {
        itemDashboard.addActionListener(e -> abrirFrmDashboard());
        itemUsuarios.addActionListener(e -> abrirFrmUsuario());
        itemClientes.addActionListener(e -> abrirFrmCliente());
        itemGarantias.addActionListener(e -> abrirFrmGarantia());
        itemPrestamos.addActionListener(e -> abrirFrmPrestamo());
        itemPagos.addActionListener(e -> abrirFrmPago());
        itemRenovaciones.addActionListener(e -> abrirFrmRenovacion());
        itemReportes.addActionListener(e -> abrirFrmReportes());
        itemAuditoria.addActionListener(e -> abrirFrmAuditoria());
        itemSalir.addActionListener(e -> cerrarSesion());
    }

    // =====================================================
    // VALIDACIÓN DE PERMISO
    // =====================================================

    private boolean verificarAccesoAdmin(String nombreModulo) {
        if (!usuarioAutenticado.esAdmin()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Acceso denegado. Solo un usuario con rol ADMIN puede ingresar a: " + nombreModulo,
                    "Permiso insuficiente",
                    JOptionPane.WARNING_MESSAGE
            );
            return false;
        }
        return true;
    }

    // =====================================================
    // CERRAR SESIÓN
    // =====================================================

    private void cerrarSesion() {
        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Desea cerrar la sesión actual?",
                "Cerrar sesión",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            dispose();
            new FrmLogin().setVisible(true);
        }
    }

    // =====================================================
    // GETTERS
    // =====================================================

    public JDesktopPane getEscritorio() {
        return escritorio;
    }

    public Usuario getUsuarioAutenticado() {
        return usuarioAutenticado;
    }

    // =====================================================
    // DASHBOARD
    // =====================================================

    private void abrirFrmDashboard() {
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmDashboard dashboard) {
                dashboard.cargarDatos();
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmDashboard());
    }

    // =====================================================
    // REPORTES (SOLO ADMIN)
    // =====================================================

    private void abrirFrmReportes() {
        if (!verificarAccesoAdmin("Centro de reportes")) {
            return;
        }
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmReportes) {
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmReportes());
    }

    // =====================================================
    // CLIENTES
    // =====================================================

    private void abrirFrmCliente() {
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmCliente) {
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmCliente(usuarioAutenticado));
    }

    // =====================================================
    // GARANTÍAS
    // =====================================================

    private void abrirFrmGarantia() {
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmGarantia) {
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmGarantia(usuarioAutenticado));
    }

    // =====================================================
    // PRÉSTAMOS
    // =====================================================

    private void abrirFrmPrestamo() {
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmPrestamo) {
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmPrestamo(usuarioAutenticado));
    }

    // =====================================================
    // PAGOS
    // =====================================================

    private void abrirFrmPago() {
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmPago) {
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmPago(usuarioAutenticado));
    }

    // =====================================================
    // USUARIOS (SOLO ADMIN)
    // =====================================================

    private void abrirFrmUsuario() {
        if (!verificarAccesoAdmin("Gestión de usuarios")) {
            return;
        }
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmUsuario) {
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmUsuario(usuarioAutenticado));
    }

    // =====================================================
    // AUDITORÍA (SOLO ADMIN)
    // =====================================================

    private void abrirFrmAuditoria() {
        if (!verificarAccesoAdmin("Historial de auditoría")) {
            return;
        }
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmAuditoria) {
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmAuditoria());
    }

    // =====================================================
    // RENOVACIONES
    // =====================================================

    private void abrirFrmRenovacion() {
        for (var ventana : escritorio.getAllFrames()) {
            if (ventana instanceof FrmRenovacion) {
                seleccionarVentana(ventana);
                return;
            }
        }
        abrirVentanaCentrada(new FrmRenovacion(usuarioAutenticado));
    }

    // =====================================================
    // SELECCIONAR VENTANA YA ABIERTA
    // =====================================================

    private void seleccionarVentana(javax.swing.JInternalFrame ventana) {
        try {
            if (ventana.isIcon()) {
                ventana.setIcon(false);
            }
            ventana.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
        ventana.toFront();
    }

    // =====================================================
    // ABRIR VENTANA CENTRADA
    // =====================================================

    private void abrirVentanaCentrada(javax.swing.JInternalFrame ventana) {
        escritorio.add(ventana);
        ventana.setLocation(
                Math.max(0, (escritorio.getWidth() - ventana.getWidth()) / 2),
                Math.max(0, (escritorio.getHeight() - ventana.getHeight()) / 2)
        );
        ventana.setVisible(true);
        seleccionarVentana(ventana);
    }
}