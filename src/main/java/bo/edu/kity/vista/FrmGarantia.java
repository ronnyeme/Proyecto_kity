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

import bo.edu.kity.dao.ClienteDAO;
import bo.edu.kity.dao.GarantiaDAO;
import bo.edu.kity.dao.PrestamoDAO;
import bo.edu.kity.modelo.Cliente;
import bo.edu.kity.modelo.Garantia;
import bo.edu.kity.modelo.ItemCombo;
import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.servicio.AuditoriaServicio;
import bo.edu.kity.util.EstiloUI;

public class FrmGarantia extends JInternalFrame {

    // =====================================================
    // COLORES GENERALES (UNIFICADOS CON EstiloUI)
    // =====================================================

    private static final Color COLOR_FONDO = EstiloUI.FONDO;
    private static final Color COLOR_PANEL = EstiloUI.PANEL;
    private static final Color COLOR_TITULO = EstiloUI.TEXTO_TITULO;
    private static final Color COLOR_SUBTITULO = EstiloUI.TEXTO_SUBTITULO;
    private static final Color COLOR_BORDE = EstiloUI.BORDE;
    private static final Color COLOR_CAMPO_BLOQUEADO = EstiloUI.CAMPO_BLOQUEADO;

    // =====================================================
    // COLORES DE ESTADO (SEMÁFORO)
    // =====================================================

    private static final Color VERDE_FONDO = new Color(198, 239, 206);
    private static final Color VERDE_TEXTO = new Color(0, 97, 0);

    private static final Color AMARILLO_FONDO = new Color(255, 235, 156);
    private static final Color AMARILLO_TEXTO = new Color(156, 101, 0);

    private static final Color AZUL_FONDO = new Color(207, 226, 243);
    private static final Color AZUL_TEXTO = new Color(31, 78, 121);

    private static final Color ROJO_FONDO = new Color(255, 199, 206);
    private static final Color ROJO_TEXTO = new Color(156, 0, 6);

    // =====================================================
    // OPCIONES DE TIPO DE GARANTÍA
    // =====================================================

    private static final String[] TIPOS_GARANTIA = {
            "Electrodoméstico",
            "Electrónico / Celular",
            "Computadora / Laptop",
            "Televisor / Audio",
            "Herramienta",
            "Joya / Oro / Plata",
            "Reloj",
            "Bicicleta / Vehículo",
            "Instrumento musical",
            "Videojuegos / Consola",
            "Mueble",
            "Otros"
    };

    // =====================================================
    // CAMPOS
    // =====================================================

    private final JTextField txtIdGarantia;
    private final JTextField txtCodigoGarantia;
    private final JComboBox<String> cmbTipo;
    private final JTextField txtOtroTipo;
    private final JTextField txtDescripcion;
    private final JTextField txtMarca;
    private final JTextField txtModelo;
    private final JTextField txtSerie;
    private final JTextField txtColor;
    private final JTextField txtValorEstimado;
    private final JTextField txtObservaciones;

    private final JComboBox<ItemCombo> cmbCliente;
    private final JComboBox<String> cmbEstado;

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

    private final JTable tablaGarantias;
    private final DefaultTableModel modeloTabla;

    // =====================================================
    // DAO Y SERVICIOS
    // =====================================================

    private final AuditoriaServicio auditoriaServicio;
    private final Usuario usuarioAutenticado;
    private final GarantiaDAO garantiaDAO;
    private final ClienteDAO clienteDAO;
    private final PrestamoDAO prestamoDAO;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmGarantia(Usuario usuarioAutenticado) {

        super(
                "Gestión de Garantías",
                true,
                true,
                true,
                true
        );

        this.usuarioAutenticado = usuarioAutenticado;

        garantiaDAO = new GarantiaDAO();
        clienteDAO = new ClienteDAO();
        prestamoDAO = new PrestamoDAO();
        auditoriaServicio = new AuditoriaServicio();

        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 580));

        // CAMPOS
        txtIdGarantia = new JTextField(18);
        txtCodigoGarantia = new JTextField(18);
        cmbTipo = new JComboBox<>(TIPOS_GARANTIA);
        txtOtroTipo = new JTextField(18);
        txtDescripcion = new JTextField(18);
        txtMarca = new JTextField(18);
        txtModelo = new JTextField(18);
        txtSerie = new JTextField(18);
        txtColor = new JTextField(18);
        txtValorEstimado = new JTextField(18);
        txtObservaciones = new JTextField(18);

        // CAMPOS AUTOMÁTICOS
        txtIdGarantia.setEditable(false);
        txtCodigoGarantia.setEditable(false);
        aplicarEstiloCampoBloqueado(txtIdGarantia);
        aplicarEstiloCampoBloqueado(txtCodigoGarantia);

        // OTRO TIPO (inicia bloqueado)
        txtOtroTipo.setEditable(false);
        txtOtroTipo.setToolTipText("Especifique el tipo cuando seleccione 'Otros'.");
        aplicarEstiloCampoBloqueado(txtOtroTipo);

        // CLIENTE / PROPIETARIO
        cmbCliente = new JComboBox<>();

        // ESTADOS
        cmbEstado = new JComboBox<>(new String[]{
                "DISPONIBLE",
                "EMPEÑADA",
                "LIBERADA",
                "VENDIDA"
        });
        cmbEstado.setRenderer(new EstadoGarantiaComboRenderer());

        // BOTONES
        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnBuscar = new JButton("Buscar");
        btnLimpiar = new JButton("Limpiar");

        configurarBoton(btnNuevo);
        configurarBoton(btnGuardar);
        configurarBoton(btnActualizar);
        configurarBoton(btnEliminar);
        configurarBoton(btnBuscar);
        configurarBoton(btnLimpiar);

        EstiloUI.botonNeutro(btnNuevo);
        EstiloUI.botonExito(btnGuardar);
        EstiloUI.botonPrimario(btnActualizar);
        EstiloUI.botonPeligro(btnEliminar);
        EstiloUI.botonPrimario(btnBuscar);
        EstiloUI.botonNeutro(btnLimpiar);

        // TABLA
        modeloTabla = new DefaultTableModel(
                new Object[]{
                        "ID",
                        "Código",
                        "Cliente",
                        "Tipo",
                        "Descripción",
                        "Marca",
                        "Modelo",
                        "Serie",
                        "Color",
                        "Valor estimado",
                        "Observaciones",
                        "Estado",
                        "Fecha"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaGarantias = new JTable(modeloTabla);
        tablaGarantias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaGarantias.setAutoCreateRowSorter(true);

        configurarTabla();
        construirInterfaz();
        configurarEventos();
        cargarClientes();
        cargarGarantias();
        limpiarFormulario();
    }

    // =====================================================
    // INTERFAZ
    // =====================================================

    private void construirInterfaz() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBackground(COLOR_FONDO);
        panelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));

        panelPrincipal.add(crearPanelEncabezado(), BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new BorderLayout(10, 12));
        panelCentro.setOpaque(false);

        JPanel panelSuperior = new JPanel(new BorderLayout(0, 10));
        panelSuperior.setOpaque(false);
        panelSuperior.add(crearPanelDatos(), BorderLayout.CENTER);
        panelSuperior.add(crearPanelBotones(), BorderLayout.SOUTH);

        panelCentro.add(panelSuperior, BorderLayout.NORTH);

        JScrollPane scrollTabla = new JScrollPane(tablaGarantias);
        scrollTabla.setPreferredSize(new Dimension(1000, 320));
        scrollTabla.setMinimumSize(new Dimension(800, 250));
        scrollTabla.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                " Garantías registradas "
        ));
        scrollTabla.getViewport().setBackground(Color.WHITE);

        panelCentro.add(scrollTabla, BorderLayout.CENTER);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        JScrollPane scrollGeneral = new JScrollPane(panelPrincipal);
        scrollGeneral.setBorder(null);
        scrollGeneral.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollGeneral.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollGeneral.getVerticalScrollBar().setUnitIncrement(16);
        scrollGeneral.getHorizontalScrollBar().setUnitIncrement(16);
        scrollGeneral.getViewport().setBackground(COLOR_FONDO);

        setContentPane(scrollGeneral);
    }

    // =====================================================
    // ENCABEZADO
    // =====================================================

    private JPanel crearPanelEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                new EmptyBorder(12, 18, 12, 18)
        ));

        JPanel textos = new JPanel(new GridBagLayout());
        textos.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblTitulo = new JLabel("GESTIÓN DE GARANTÍAS");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setForeground(COLOR_TITULO);
        textos.add(lblTitulo, gbc);

        gbc.gridy = 1;
        JLabel lblSubtitulo = new JLabel("Registro, control y seguimiento de garantías");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSubtitulo.setForeground(COLOR_SUBTITULO);
        textos.add(lblSubtitulo, gbc);

        panel.add(textos, BorderLayout.WEST);
        return panel;
    }

    // =====================================================
    // PANEL DE DATOS
    // =====================================================

    private JPanel crearPanelDatos() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COLOR_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                new EmptyBorder(12, 15, 12, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // DATOS PRINCIPALES
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.weightx = 1;
        panel.add(crearTituloSeccion("Información general"), gbc);

        gbc.gridwidth = 1;

        agregarCampo(panel, gbc, 0, 1, "ID:", txtIdGarantia);
        agregarCampo(panel, gbc, 2, 1, "Código:", txtCodigoGarantia);
        agregarComboCliente(panel, gbc, 0, 2, "Cliente / propietario:", cmbCliente);

        // TIPO (COMBO + OTRO)
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(lblTipo, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        cmbTipo.setPreferredSize(new Dimension(190, 28));
        panel.add(cmbTipo, gbc);

        agregarCampo(panel, gbc, 2, 3, "Especificar (Otros):", txtOtroTipo);

        agregarCampo(panel, gbc, 0, 4, "Descripción:", txtDescripcion);
        agregarCampo(panel, gbc, 2, 4, "Marca:", txtMarca);
        agregarCampo(panel, gbc, 0, 5, "Modelo:", txtModelo);
        agregarCampo(panel, gbc, 2, 5, "Serie:", txtSerie);
        agregarCampo(panel, gbc, 0, 6, "Color:", txtColor);

        // DATOS DE VALOR
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 4;
        JLabel lblDetalle = crearTituloSeccion("Valor y estado");
        lblDetalle.setBorder(new EmptyBorder(10, 0, 2, 0));
        panel.add(lblDetalle, gbc);

        gbc.gridwidth = 1;

        agregarCampo(panel, gbc, 0, 8, "Valor estimado (Bs.):", txtValorEstimado);

        gbc.gridx = 2;
        gbc.gridy = 8;
        gbc.weightx = 0;
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setFont(new Font("SansSerif", Font.BOLD, 12));
        panel.add(lblEstado, gbc);

        gbc.gridx = 3;
        gbc.weightx = 1;
        cmbEstado.setPreferredSize(new Dimension(190, 28));
        panel.add(cmbEstado, gbc);

        agregarCampo(panel, gbc, 0, 9, "Observaciones:", txtObservaciones);

        return panel;
    }

    // =====================================================
    // PANEL BOTONES
    // =====================================================

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panel.setOpaque(false);

        panel.add(btnNuevo);
        panel.add(btnGuardar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnBuscar);
        panel.add(btnLimpiar);

        return panel;
    }

    // =====================================================
    // ESTILOS Y HELPERS
    // =====================================================

    private JLabel crearTituloSeccion(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(COLOR_TITULO);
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

        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(label, gbc);

        gbc.gridx = columna + 1;
        gbc.weightx = 1;
        campo.setPreferredSize(new Dimension(190, 28));
        panel.add(campo, gbc);
    }

    private void agregarComboCliente(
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

        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(label, gbc);

        gbc.gridx = columna + 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;
        combo.setPreferredSize(new Dimension(420, 28));
        panel.add(combo, gbc);

        gbc.gridwidth = 1;
    }

    private void aplicarEstiloCampoBloqueado(JTextField campo) {
        campo.setBackground(COLOR_CAMPO_BLOQUEADO);
        campo.setForeground(new Color(80, 85, 95));
    }

    private void restaurarEstiloCampoEditable(JTextField campo) {
        campo.setBackground(Color.WHITE);
        campo.setForeground(Color.BLACK);
    }

    private void configurarBoton(JButton boton) {
        boton.setPreferredSize(new Dimension(125, 32));
        boton.setFocusPainted(false);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 12));
    }

    // =====================================================
    // TABLA
    // =====================================================

    private void configurarTabla() {
        // Efecto cebra, encabezado moderno y centrado global
        EstiloUI.estilizarTabla(tablaGarantias, 11);

        // Semáforo con fondo de color en columna Estado (11)
        tablaGarantias.getColumnModel().getColumn(11).setCellRenderer(new EstadoGarantiaRenderer());

        tablaGarantias.getColumnModel().getColumn(0).setPreferredWidth(45);
        tablaGarantias.getColumnModel().getColumn(1).setPreferredWidth(90);
        tablaGarantias.getColumnModel().getColumn(2).setPreferredWidth(140);
        tablaGarantias.getColumnModel().getColumn(3).setPreferredWidth(150);
        tablaGarantias.getColumnModel().getColumn(8).setPreferredWidth(100);
        tablaGarantias.getColumnModel().getColumn(11).setPreferredWidth(120);
    }

    // =====================================================
    // RENDERER DE ESTADO EN TABLA
    // =====================================================

    private class EstadoGarantiaRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column
        ) {
            Component componente = super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column
            );

            String estado = value == null ? "" : value.toString().toUpperCase();
            setHorizontalAlignment(SwingConstants.CENTER);
            setFont(getFont().deriveFont(Font.BOLD));
            setText(estado);

            if (isSelected) {
                componente.setBackground(table.getSelectionBackground());
                componente.setForeground(table.getSelectionForeground());
                return componente;
            }

            switch (estado) {
                case "DISPONIBLE" -> {
                    componente.setBackground(VERDE_FONDO);
                    componente.setForeground(VERDE_TEXTO);
                }
                case "EMPEÑADA" -> {
                    componente.setBackground(AMARILLO_FONDO);
                    componente.setForeground(AMARILLO_TEXTO);
                }
                case "LIBERADA" -> {
                    componente.setBackground(AZUL_FONDO);
                    componente.setForeground(AZUL_TEXTO);
                }
                case "VENDIDA" -> {
                    componente.setBackground(ROJO_FONDO);
                    componente.setForeground(ROJO_TEXTO);
                }
                default -> {
                    componente.setBackground(Color.WHITE);
                    componente.setForeground(Color.BLACK);
                }
            }

            return componente;
        }
    }

    // =====================================================
    // RENDERER DEL COMBO ESTADO
    // =====================================================

    private class EstadoGarantiaComboRenderer extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(
                JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus
        ) {
            JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus
            );

            String estado = value == null ? "" : value.toString().toUpperCase();
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setFont(label.getFont().deriveFont(Font.BOLD));

            switch (estado) {
                case "DISPONIBLE" -> {
                    label.setText("●  DISPONIBLE");
                    if (!isSelected) {
                        label.setBackground(VERDE_FONDO);
                        label.setForeground(VERDE_TEXTO);
                    }
                }
                case "EMPEÑADA" -> {
                    label.setText("●  EMPEÑADA");
                    if (!isSelected) {
                        label.setBackground(AMARILLO_FONDO);
                        label.setForeground(AMARILLO_TEXTO);
                    }
                }
                case "LIBERADA" -> {
                    label.setText("●  LIBERADA");
                    if (!isSelected) {
                        label.setBackground(AZUL_FONDO);
                        label.setForeground(AZUL_TEXTO);
                    }
                }
                case "VENDIDA" -> {
                    label.setText("●  VENDIDA");
                    if (!isSelected) {
                        label.setBackground(ROJO_FONDO);
                        label.setForeground(ROJO_TEXTO);
                    }
                }
                default -> label.setText(estado);
            }

            return label;
        }
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {
        btnNuevo.addActionListener(e -> prepararNuevo());
        btnGuardar.addActionListener(e -> guardarGarantia());
        btnActualizar.addActionListener(e -> actualizarGarantia());
        btnEliminar.addActionListener(e -> eliminarGarantia());
        btnBuscar.addActionListener(e -> buscarGarantiaPorCodigo());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        cmbTipo.addActionListener(e -> actualizarCampoOtroTipo());

        tablaGarantias.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarGarantiaSeleccionada();
            }
        });
    }

    private void actualizarCampoOtroTipo() {
        boolean esOtros = "Otros".equals(cmbTipo.getSelectedItem());
        txtOtroTipo.setEditable(esOtros);

        if (esOtros) {
            restaurarEstiloCampoEditable(txtOtroTipo);
            txtOtroTipo.requestFocus();
        } else {
            txtOtroTipo.setText("");
            aplicarEstiloCampoBloqueado(txtOtroTipo);
        }
    }

    private String obtenerTipoSeleccionado() {
        Object seleccionado = cmbTipo.getSelectedItem();
        if (seleccionado == null) {
            return "";
        }
        String tipo = seleccionado.toString();
        if ("Otros".equals(tipo)) {
            return txtOtroTipo.getText().trim();
        }
        return tipo;
    }

    private void seleccionarTipoEnCombo(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            cmbTipo.setSelectedIndex(0);
            actualizarCampoOtroTipo();
            return;
        }

        for (int i = 0; i < cmbTipo.getItemCount(); i++) {
            String item = cmbTipo.getItemAt(i);
            if (!"Otros".equals(item) && item.equalsIgnoreCase(tipo.trim())) {
                cmbTipo.setSelectedIndex(i);
                actualizarCampoOtroTipo();
                return;
            }
        }

        // Si es un tipo personalizado previo, seleccionar "Otros" y mostrarlo
        cmbTipo.setSelectedItem("Otros");
        txtOtroTipo.setEditable(true);
        restaurarEstiloCampoEditable(txtOtroTipo);
        txtOtroTipo.setText(tipo.trim());
    }

    // =====================================================
    // CARGAR CLIENTES ACTIVOS (ÚLTIMO → PRIMERO)
    // =====================================================

    private void cargarClientes() {
        int idSeleccionado = obtenerIdClienteSeleccionado();
        cmbCliente.removeAllItems();

        List<Cliente> clientes = clienteDAO.listar();

        for (int i = clientes.size() - 1; i >= 0; i--) {
            Cliente cliente = clientes.get(i);
            if (cliente.isEstado()) {
                cmbCliente.addItem(new ItemCombo(
                        cliente.getIdCliente(),
                        cliente.getCi() + " - " + cliente.obtenerNombreCompleto()
                ));
            }
        }

        if (idSeleccionado > 0) {
            seleccionarClienteCombo(idSeleccionado);
        }

        if (cmbCliente.getSelectedIndex() < 0 && cmbCliente.getItemCount() > 0) {
            cmbCliente.setSelectedIndex(0);
        }
    }

    // =====================================================
    // PREPARAR NUEVO
    // =====================================================

    private void prepararNuevo() {
        limpiarFormulario();
        cmbTipo.requestFocus();
    }

    // =====================================================
    // GUARDAR GARANTÍA
    // =====================================================

    private void guardarGarantia() {
        if (!validarFormulario()) {
            return;
        }

        Garantia garantia = obtenerGarantiaFormulario();
        boolean resultado = garantiaDAO.insertar(garantia);

        if (resultado) {
            auditoriaServicio.registrar(
                    usuarioAutenticado.getIdUsuario(),
                    "REGISTRAR_GARANTIA",
                    "Registró la garantía " + garantia.getCodigoGarantia()
                            + " - " + garantia.getDescripcion()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Garantía " + garantia.getCodigoGarantia() + " registrada correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpiarFormulario();
            javax.swing.SwingUtilities.invokeLater(this::cargarGarantias);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar la garantía.\nVerifique que la serie no esté duplicada.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            generarCodigoGarantia();
        }
    }

    // =====================================================
    // ACTUALIZAR
    // =====================================================

    private void actualizarGarantia() {
        if (txtIdGarantia.getText().isBlank()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione una garantía de la tabla.",
                    "Garantía no seleccionada",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!validarFormulario()) {
            return;
        }

        Garantia garantia = obtenerGarantiaFormulario();
        garantia.setIdGarantia(Integer.parseInt(txtIdGarantia.getText().trim()));

        Garantia garantiaActual = garantiaDAO.buscarPorId(garantia.getIdGarantia());

        if (garantiaActual == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "La garantía ya no existe.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            cargarGarantias();
            limpiarFormulario();
            return;
        }

        boolean eraVendida = "VENDIDA".equalsIgnoreCase(garantiaActual.getEstado());
        boolean quiereCambiarEstadoVendida = eraVendida
                && !"VENDIDA".equalsIgnoreCase(garantia.getEstado());

        if (quiereCambiarEstadoVendida) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se puede cambiar el estado de una garantía VENDIDA.\n\n"
                            + "El estado VENDIDA es definitivo.",
                    "Estado definitivo",
                    JOptionPane.WARNING_MESSAGE
            );
            cmbEstado.setSelectedItem("VENDIDA");
            return;
        }

        boolean tienePrestamoPendiente = prestamoDAO.garantiaTienePrestamoPendiente(
                garantia.getIdGarantia()
        );

        boolean cambioPropietario = garantiaActual.getIdCliente() != garantia.getIdCliente();

        if (cambioPropietario && tienePrestamoPendiente) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se puede cambiar el propietario de esta garantía.\n\n"
                            + "La garantía tiene un préstamo ACTIVO o VENCIDO con saldo pendiente.\n\n"
                            + "Primero debe cancelar el préstamo correspondiente.",
                    "Cambio de propietario bloqueado",
                    JOptionPane.WARNING_MESSAGE
            );
            asegurarClienteEnCombo(garantiaActual.getIdCliente());
            seleccionarClienteCombo(garantiaActual.getIdCliente());
            return;
        }

        if (tienePrestamoPendiente && !"EMPEÑADA".equalsIgnoreCase(garantia.getEstado())) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se puede cambiar el estado de esta garantía.\n\n"
                            + "Tiene un préstamo ACTIVO o VENCIDO con saldo pendiente.\n\n"
                            + "Mientras exista deuda pendiente, la garantía debe permanecer EMPEÑADA.",
                    "Cambio de estado bloqueado",
                    JOptionPane.WARNING_MESSAGE
            );
            cmbEstado.setSelectedItem("EMPEÑADA");
            return;
        }

        garantia.setFechaRegistro(garantiaActual.getFechaRegistro());
        boolean resultado = garantiaDAO.actualizar(garantia);

        if (resultado) {
            auditoriaServicio.registrar(
                    usuarioAutenticado.getIdUsuario(),
                    "ACTUALIZAR_GARANTIA",
                    "Actualizó la garantía " + garantia.getCodigoGarantia()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Garantía actualizada correctamente.",
                    "Actualización exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarGarantias();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo actualizar la garantía.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // ELIMINAR
    // =====================================================

    private void eliminarGarantia() {
        if (txtIdGarantia.getText().isBlank()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione una garantía de la tabla.",
                    "Garantía no seleccionada",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar esta garantía?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        int idGarantia = Integer.parseInt(txtIdGarantia.getText().trim());
        boolean resultado = garantiaDAO.eliminar(idGarantia);

        if (resultado) {
            JOptionPane.showMessageDialog(
                    this,
                    "Garantía eliminada correctamente.",
                    "Eliminación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );
            cargarGarantias();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo eliminar la garantía.\nPuede estar relacionada con un préstamo.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // BUSCAR
    // =====================================================

    private void buscarGarantiaPorCodigo() {
        String codigo = JOptionPane.showInputDialog(
                this,
                "Ingrese el código de la garantía:",
                "Buscar garantía",
                JOptionPane.QUESTION_MESSAGE
        );

        if (codigo == null || codigo.isBlank()) {
            return;
        }

        for (Garantia garantia : garantiaDAO.listar()) {
            if (garantia.getCodigoGarantia().equalsIgnoreCase(codigo.trim())) {
                cargarGarantiaEnFormulario(garantia);
                seleccionarFila(garantia.getIdGarantia());
                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "No se encontró una garantía con ese código.",
                "Sin resultados",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =====================================================
    // VALIDAR
    // =====================================================

    private boolean validarFormulario() {
        if (cmbCliente.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar el cliente propietario de la garantía.",
                    "Cliente obligatorio",
                    JOptionPane.WARNING_MESSAGE
            );
            return false;
        }

        if ("Otros".equals(cmbTipo.getSelectedItem()) && txtOtroTipo.getText().isBlank()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debe especificar el tipo de garantía en el campo 'Especificar (Otros)'.",
                    "Tipo obligatorio",
                    JOptionPane.WARNING_MESSAGE
            );
            txtOtroTipo.requestFocus();
            return false;
        }

        if (txtCodigoGarantia.getText().isBlank()
                || obtenerTipoSeleccionado().isBlank()
                || txtDescripcion.getText().isBlank()
                || txtValorEstimado.getText().isBlank()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Código, tipo, descripción y valor estimado son obligatorios.",
                    "Campos obligatorios",
                    JOptionPane.WARNING_MESSAGE
            );
            return false;
        }

        try {
            double valor = Double.parseDouble(txtValorEstimado.getText().trim());
            if (valor <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "El valor estimado debe ser mayor que cero.",
                        "Valor incorrecto",
                        JOptionPane.WARNING_MESSAGE
                );
                txtValorEstimado.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "El valor estimado debe ser numérico.",
                    "Dato incorrecto",
                    JOptionPane.WARNING_MESSAGE
            );
            txtValorEstimado.requestFocus();
            return false;
        }

        return true;
    }

    // =====================================================
    // OBTENER GARANTÍA
    // =====================================================

    private Garantia obtenerGarantiaFormulario() {
        Garantia garantia = new Garantia();
        ItemCombo clienteSeleccionado = (ItemCombo) cmbCliente.getSelectedItem();

        garantia.setIdCliente(clienteSeleccionado.getId());
        garantia.setCodigoGarantia(txtCodigoGarantia.getText().trim());
        garantia.setTipo(obtenerTipoSeleccionado());
        garantia.setDescripcion(txtDescripcion.getText().trim());
        garantia.setMarca(convertirVacioEnNull(txtMarca.getText()));
        garantia.setModelo(convertirVacioEnNull(txtModelo.getText()));
        garantia.setSerie(convertirVacioEnNull(txtSerie.getText()));
        garantia.setColor(convertirVacioEnNull(txtColor.getText()));
        garantia.setValorEstimado(Double.parseDouble(txtValorEstimado.getText().trim()));
        garantia.setObservaciones(convertirVacioEnNull(txtObservaciones.getText()));
        garantia.setEstado(cmbEstado.getSelectedItem().toString());
        garantia.setFechaRegistro(LocalDate.now());

        return garantia;
    }

    // =====================================================
    // UTILIDADES
    // =====================================================

    private String convertirVacioEnNull(String valor) {
        if (valor == null || valor.trim().isBlank()) {
            return null;
        }
        return valor.trim();
    }

    private String valorSeguro(String valor) {
        return valor == null ? "" : valor;
    }

    // =====================================================
    // CARGAR GARANTÍAS
    // =====================================================

    private void cargarGarantias() {
        modeloTabla.setRowCount(0);
        List<Garantia> garantias = garantiaDAO.listar();

        for (Garantia garantia : garantias) {
            modeloTabla.addRow(new Object[]{
                    garantia.getIdGarantia(),
                    garantia.getCodigoGarantia(),
                    obtenerNombreCliente(garantia.getIdCliente()),
                    garantia.getTipo(),
                    garantia.getDescripcion(),
                    garantia.getMarca(),
                    garantia.getModelo(),
                    garantia.getSerie(),
                    garantia.getColor(),
                    garantia.getValorEstimado(),
                    garantia.getObservaciones(),
                    garantia.getEstado(),
                    garantia.getFechaRegistro()
            });
        }

        modeloTabla.fireTableDataChanged();
        tablaGarantias.revalidate();
        tablaGarantias.repaint();

        if (tablaGarantias.getRowCount() > 0) {
            tablaGarantias.scrollRectToVisible(tablaGarantias.getCellRect(0, 0, true));
        }
    }

    // =====================================================
    // GARANTÍA SELECCIONADA
    // =====================================================

    private void cargarGarantiaSeleccionada() {
        int filaVista = tablaGarantias.getSelectedRow();
        if (filaVista < 0) {
            actualizarEstadoBotones();
            return;
        }

        int filaModelo = tablaGarantias.convertRowIndexToModel(filaVista);
        int idGarantia = Integer.parseInt(modeloTabla.getValueAt(filaModelo, 0).toString());

        Garantia garantia = garantiaDAO.buscarPorId(idGarantia);
        if (garantia != null) {
            cargarGarantiaEnFormulario(garantia);
        }
    }

    // =====================================================
    // CARGAR EN FORMULARIO
    // =====================================================

    private void cargarGarantiaEnFormulario(Garantia garantia) {
        txtIdGarantia.setText(String.valueOf(garantia.getIdGarantia()));
        txtCodigoGarantia.setText(valorSeguro(garantia.getCodigoGarantia()));

        asegurarClienteEnCombo(garantia.getIdCliente());
        seleccionarClienteCombo(garantia.getIdCliente());

        boolean tienePrestamoPendiente = prestamoDAO.garantiaTienePrestamoPendiente(
                garantia.getIdGarantia()
        );
        cmbCliente.setEnabled(!tienePrestamoPendiente);
        cmbEstado.setEnabled(!tienePrestamoPendiente);

        seleccionarTipoEnCombo(garantia.getTipo());

        txtDescripcion.setText(valorSeguro(garantia.getDescripcion()));
        txtMarca.setText(valorSeguro(garantia.getMarca()));
        txtModelo.setText(valorSeguro(garantia.getModelo()));
        txtSerie.setText(valorSeguro(garantia.getSerie()));
        txtColor.setText(valorSeguro(garantia.getColor()));
        txtValorEstimado.setText(String.valueOf(garantia.getValorEstimado()));
        txtObservaciones.setText(valorSeguro(garantia.getObservaciones()));
        cmbEstado.setSelectedItem(garantia.getEstado());

        actualizarEstadoBotones();
    }

    // =====================================================
    // CLIENTE / PROPIETARIO
    // =====================================================

    private String obtenerNombreCliente(int idCliente) {
        Cliente cliente = clienteDAO.buscarPorId(idCliente);
        if (cliente == null) {
            return "Cliente " + idCliente;
        }
        return cliente.obtenerNombreCompleto();
    }

    private void asegurarClienteEnCombo(int idCliente) {
        for (int i = 0; i < cmbCliente.getItemCount(); i++) {
            ItemCombo item = cmbCliente.getItemAt(i);
            if (item.getId() == idCliente) {
                return;
            }
        }

        Cliente cliente = clienteDAO.buscarPorId(idCliente);
        if (cliente != null) {
            cmbCliente.addItem(new ItemCombo(
                    cliente.getIdCliente(),
                    cliente.getCi() + " - " + cliente.obtenerNombreCompleto()
                            + (cliente.isEstado() ? "" : " [INACTIVO]")
            ));
        }
    }

    private void seleccionarClienteCombo(int idCliente) {
        for (int i = 0; i < cmbCliente.getItemCount(); i++) {
            ItemCombo item = cmbCliente.getItemAt(i);
            if (item.getId() == idCliente) {
                cmbCliente.setSelectedIndex(i);
                return;
            }
        }
    }

    private int obtenerIdClienteSeleccionado() {
        Object seleccionado = cmbCliente.getSelectedItem();
        if (seleccionado instanceof ItemCombo) {
            return ((ItemCombo) seleccionado).getId();
        }
        return 0;
    }

    // =====================================================
    // SELECCIONAR FILA
    // =====================================================

    private void seleccionarFila(int idGarantia) {
        for (int fila = 0; fila < modeloTabla.getRowCount(); fila++) {
            int idTabla = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
            if (idTabla == idGarantia) {
                int filaVista = tablaGarantias.convertRowIndexToView(fila);
                tablaGarantias.setRowSelectionInterval(filaVista, filaVista);
                tablaGarantias.scrollRectToVisible(tablaGarantias.getCellRect(filaVista, 0, true));
                break;
            }
        }
    }

    // =====================================================
    // GENERAR CÓDIGO AUTOMÁTICO
    // =====================================================

    private void generarCodigoGarantia() {
        String siguienteCodigo = garantiaDAO.generarSiguienteCodigo();
        if (siguienteCodigo != null && !siguienteCodigo.isBlank()) {
            txtCodigoGarantia.setText(siguienteCodigo);
        } else {
            txtCodigoGarantia.setText("");
            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo generar el código automático de la garantía.",
                    "Código de garantía",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // =====================================================
    // LIMPIAR
    // =====================================================

    private void limpiarFormulario() {
        txtIdGarantia.setText("");
        cargarClientes();
        generarCodigoGarantia();

        cmbTipo.setSelectedIndex(0);
        actualizarCampoOtroTipo();

        txtDescripcion.setText("");
        txtMarca.setText("");
        txtModelo.setText("");
        txtSerie.setText("");
        txtColor.setText("");
        txtValorEstimado.setText("");
        txtObservaciones.setText("");

        cmbEstado.setSelectedItem("DISPONIBLE");
        cmbCliente.setEnabled(true);
        cmbEstado.setEnabled(true);

        tablaGarantias.clearSelection();
        actualizarEstadoBotones();
        cmbTipo.requestFocus();
    }

    // =====================================================
    // ESTADO BOTONES
    // =====================================================

    private void actualizarEstadoBotones() {
        boolean garantiaSeleccionada = !txtIdGarantia.getText().isBlank();
        btnActualizar.setEnabled(garantiaSeleccionada);
        btnEliminar.setEnabled(garantiaSeleccionada);
        btnGuardar.setEnabled(!garantiaSeleccionada);
    }
}