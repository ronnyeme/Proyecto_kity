package bo.edu.kity.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import bo.edu.kity.dao.AuditoriaDAO;
import bo.edu.kity.dao.UsuarioDAO;
import bo.edu.kity.modelo.Auditoria;
import bo.edu.kity.modelo.ItemCombo;
import bo.edu.kity.modelo.Usuario;

public class FrmAuditoria extends JInternalFrame {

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

    private static final Color COLOR_INFO_FONDO =
            new Color(235, 242, 250);

    private static final Color COLOR_INFO_TEXTO =
            new Color(45, 75, 105);

    private static final Color COLOR_SEGURIDAD_FONDO =
            new Color(240, 245, 240);

    private static final Color COLOR_SEGURIDAD_TEXTO =
            new Color(40, 100, 60);

    // =====================================================
    // FILTROS
    // =====================================================

    private final JComboBox<ItemCombo> cmbUsuario;

    private final JTextField txtAccion;
    private final JTextField txtFecha;

    // =====================================================
    // BOTONES
    // =====================================================

    private final JButton btnBuscar;
    private final JButton btnMostrarTodo;
    private final JButton btnLimpiar;

    // =====================================================
    // TABLA
    // =====================================================

    private final JTable tablaAuditoria;
    private final DefaultTableModel modeloTabla;

    // =====================================================
    // DAO
    // =====================================================

    private final AuditoriaDAO auditoriaDAO;
    private final UsuarioDAO usuarioDAO;

    // =====================================================
    // MAPA DE USUARIOS
    // =====================================================

    private final Map<Integer, String> nombresUsuarios =
            new HashMap<>();

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmAuditoria() {

        super(
                "Auditoría del Sistema",
                true,
                true,
                true,
                true
        );

        auditoriaDAO =
                new AuditoriaDAO();

        usuarioDAO =
                new UsuarioDAO();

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
        // FILTROS
        // =================================================

        cmbUsuario =
                new JComboBox<>();

        txtAccion =
                new JTextField(15);

        txtFecha =
                new JTextField(12);

        // =================================================
        // BOTONES
        // =================================================

        btnBuscar =
                new JButton(
                        "Buscar"
                );

        btnMostrarTodo =
                new JButton(
                        "Mostrar todo"
                );

        btnLimpiar =
                new JButton(
                        "Limpiar filtros"
                );

        configurarBoton(
                btnBuscar
        );

        configurarBoton(
                btnMostrarTodo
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
                                "Acción",
                                "Descripción",
                                "Fecha",
                                "Hora"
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

        tablaAuditoria =
                new JTable(
                        modeloTabla
                );

        tablaAuditoria.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tablaAuditoria.setAutoCreateRowSorter(
                true
        );

        configurarTabla();

        construirInterfaz();

        configurarEventos();

        cargarUsuarios();

        cargarAuditorias(
                auditoriaDAO.listar()
        );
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
                                10
                        )
                );

        panelCentro.setOpaque(
                false
        );

        JPanel panelFiltros =
                crearPanelFiltros();

        panelCentro.add(
                panelFiltros,
                BorderLayout.NORTH
        );

        // =================================================
        // TABLA
        // =================================================

        JScrollPane scrollTabla =
                new JScrollPane(
                        tablaAuditoria
                );

        scrollTabla.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        " Historial de auditoría "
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
        // PIE DE SEGURIDAD
        // =================================================

        JPanel panelSeguridad =
                crearPanelSeguridad();

        panelCentro.add(
                panelSeguridad,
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
                        new BorderLayout(
                                10,
                                10
                        )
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

        // =================================================
        // TÍTULOS
        // =================================================

        JPanel panelTitulos =
                new JPanel(
                        new GridBagLayout()
                );

        panelTitulos.setOpaque(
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
                        "REGISTRO DE ACTIVIDAD DEL SISTEMA"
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

        panelTitulos.add(
                lblTitulo,
                gbc
        );

        gbc.gridy = 1;

        JLabel lblSubtitulo =
                new JLabel(
                        "Consulta de operaciones y acciones registradas por los usuarios"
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

        panelTitulos.add(
                lblSubtitulo,
                gbc
        );

        panel.add(
                panelTitulos,
                BorderLayout.NORTH
        );

        // =================================================
        // MENSAJE INSTITUCIONAL
        // =================================================

        JTextArea txtInformacion =
                new JTextArea();

        txtInformacion.setText(
                "Esta sección presenta el historial real de operaciones registradas por los usuarios. "
                        + "Los registros de auditoría son de carácter informativo y de solo lectura; "
                        + "no pueden ser modificados ni eliminados desde esta interfaz, con el fin de "
                        + "preservar la integridad y trazabilidad de las operaciones realizadas en el sistema."
        );

        txtInformacion.setEditable(
                false
        );

        txtInformacion.setLineWrap(
                true
        );

        txtInformacion.setWrapStyleWord(
                true
        );

        txtInformacion.setFocusable(
                false
        );

        txtInformacion.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        txtInformacion.setForeground(
                COLOR_INFO_TEXTO
        );

        txtInformacion.setBackground(
                COLOR_INFO_FONDO
        );

        txtInformacion.setBorder(
                new EmptyBorder(
                        10,
                        12,
                        10,
                        12
                )
        );

        panel.add(
                txtInformacion,
                BorderLayout.CENTER
        );

        return panel;
    }

    // =====================================================
    // PANEL DE FILTROS
    // =====================================================

    private JPanel crearPanelFiltros() {

        JPanel panel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                10
                        )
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
                                5,
                                8,
                                5,
                                8
                        )
                )
        );

        JLabel lblUsuario =
                crearLabel(
                        "Usuario:"
                );

        JLabel lblAccion =
                crearLabel(
                        "Acción:"
                );

        JLabel lblFecha =
                crearLabel(
                        "Fecha:"
                );

        cmbUsuario.setPreferredSize(
                new Dimension(
                        220,
                        30
                )
        );

        txtAccion.setPreferredSize(
                new Dimension(
                        170,
                        30
                )
        );

        txtFecha.setPreferredSize(
                new Dimension(
                        125,
                        30
                )
        );

        txtFecha.setToolTipText(
                "Formato: AAAA-MM-DD"
        );

        panel.add(
                lblUsuario
        );

        panel.add(
                cmbUsuario
        );

        panel.add(
                lblAccion
        );

        panel.add(
                txtAccion
        );

        panel.add(
                lblFecha
        );

        panel.add(
                txtFecha
        );

        panel.add(
                btnBuscar
        );

        panel.add(
                btnMostrarTodo
        );

        panel.add(
                btnLimpiar
        );

        return panel;
    }

    // =====================================================
    // MENSAJE DE SEGURIDAD
    // =====================================================

    private JPanel crearPanelSeguridad() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        panel.setBackground(
                COLOR_SEGURIDAD_FONDO
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        190,
                                        215,
                                        195
                                )
                        ),
                        new EmptyBorder(
                                8,
                                12,
                                8,
                                12
                        )
                )
        );

        JLabel lblSeguridad =
                new JLabel(
                        "🔒 Registros protegidos — Solo lectura — "
                                + "Las operaciones mostradas corresponden al historial registrado por el sistema."
                );

        lblSeguridad.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        lblSeguridad.setForeground(
                COLOR_SEGURIDAD_TEXTO
        );

        panel.add(
                lblSeguridad,
                BorderLayout.CENTER
        );

        return panel;
    }

    // =====================================================
    // ESTILOS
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

        tablaAuditoria.setRowHeight(
                30
        );

        tablaAuditoria.setFillsViewportHeight(
                true
        );

        tablaAuditoria.setGridColor(
                new Color(
                        225,
                        228,
                        233
                )
        );

        tablaAuditoria.setShowHorizontalLines(
                true
        );

        tablaAuditoria.setShowVerticalLines(
                false
        );

        JTableHeader encabezado =
                tablaAuditoria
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

        // ID
        tablaAuditoria
                .getColumnModel()
                .getColumn(0)
                .setCellRenderer(
                        centro
                );

        // Usuario
        tablaAuditoria
                .getColumnModel()
                .getColumn(1)
                .setCellRenderer(
                        centro
                );

        // Fecha
        tablaAuditoria
                .getColumnModel()
                .getColumn(4)
                .setCellRenderer(
                        centro
                );

        // Hora
        tablaAuditoria
                .getColumnModel()
                .getColumn(5)
                .setCellRenderer(
                        centro
                );

        // =================================================
        // ANCHOS
        // =================================================

        tablaAuditoria
                .getColumnModel()
                .getColumn(0)
                .setPreferredWidth(
                        55
                );

        tablaAuditoria
                .getColumnModel()
                .getColumn(1)
                .setPreferredWidth(
                        100
                );

        tablaAuditoria
                .getColumnModel()
                .getColumn(2)
                .setPreferredWidth(
                        170
                );

        tablaAuditoria
                .getColumnModel()
                .getColumn(3)
                .setPreferredWidth(
                        480
                );

        tablaAuditoria
                .getColumnModel()
                .getColumn(4)
                .setPreferredWidth(
                        100
                );

        tablaAuditoria
                .getColumnModel()
                .getColumn(5)
                .setPreferredWidth(
                        90
                );
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {

        btnBuscar.addActionListener(
                e -> aplicarFiltros()
        );

        btnMostrarTodo.addActionListener(
                e -> {

                    cmbUsuario.setSelectedIndex(
                            0
                    );

                    txtAccion.setText("");

                    txtFecha.setText("");

                    cargarAuditorias(
                            auditoriaDAO.listar()
                    );
                }
        );

        btnLimpiar.addActionListener(
                e -> limpiarFiltros()
        );

        tablaAuditoria.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e
                    ) {

                        if (
                                e.getClickCount() == 2
                        ) {

                            mostrarDetalle();
                        }
                    }
                }
        );
    }

    // =====================================================
    // CARGAR USUARIOS
    // =====================================================

    private void cargarUsuarios() {

        cmbUsuario.removeAllItems();

        nombresUsuarios.clear();

        cmbUsuario.addItem(
                new ItemCombo(
                        0,
                        "TODOS"
                )
        );

        for (
                Usuario usuario
                : usuarioDAO.listar()
        ) {

            String nombre =
                    usuario.getUsuario()
                            + " - "
                            + usuario
                                    .obtenerNombreCompleto();

            cmbUsuario.addItem(
                    new ItemCombo(
                            usuario.getIdUsuario(),
                            nombre
                    )
            );

            nombresUsuarios.put(
                    usuario.getIdUsuario(),
                    usuario.getUsuario()
            );
        }
    }

    // =====================================================
    // FILTROS
    // =====================================================

    private void aplicarFiltros() {

        ItemCombo usuarioSeleccionado =
                (ItemCombo)
                        cmbUsuario
                                .getSelectedItem();

        String accion =
                txtAccion
                        .getText()
                        .trim();

        String fecha =
                txtFecha
                        .getText()
                        .trim();

        // =================================================
        // VALIDAR FECHA
        // =================================================

        if (!fecha.isBlank()) {

            try {

                LocalDate.parse(
                        fecha
                );

            } catch (
                    DateTimeParseException e
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "La fecha debe tener "
                                + "el formato AAAA-MM-DD.",
                        "Fecha incorrecta",
                        JOptionPane.WARNING_MESSAGE
                );

                txtFecha.requestFocus();

                return;
            }
        }

        // =================================================
        // FILTRAR
        // =================================================

        List<Auditoria> resultado =
                new ArrayList<>();

        for (
                Auditoria auditoria
                : auditoriaDAO.listar()
        ) {

            boolean coincideUsuario =
                    usuarioSeleccionado == null
                            || usuarioSeleccionado.getId() == 0
                            || auditoria.getIdUsuario()
                            == usuarioSeleccionado.getId();

            boolean coincideAccion =
                    accion.isBlank()
                            || auditoria
                            .getAccion()
                            .toLowerCase()
                            .contains(
                                    accion.toLowerCase()
                            );

            boolean coincideFecha =
                    fecha.isBlank()
                            || auditoria
                            .getFecha()
                            .toString()
                            .equals(
                                    fecha
                            );

            if (
                    coincideUsuario
                            && coincideAccion
                            && coincideFecha
            ) {

                resultado.add(
                        auditoria
                );
            }
        }

        cargarAuditorias(
                resultado
        );

        if (
                resultado.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se encontraron registros "
                            + "de auditoría con esos filtros.",
                    "Sin resultados",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // =====================================================
    // CARGAR AUDITORÍAS
    // MÁS RECIENTE → MÁS ANTIGUA
    // =====================================================

    private void cargarAuditorias(
            List<Auditoria> auditorias
    ) {

        modeloTabla.setRowCount(
                0
        );

        for (
                int i = auditorias.size() - 1;
                i >= 0;
                i--
        ) {

            Auditoria auditoria =
                    auditorias.get(i);

            modeloTabla.addRow(
                    new Object[]{
                            auditoria
                                    .getIdAuditoria(),

                            obtenerNombreUsuario(
                                    auditoria
                                            .getIdUsuario()
                            ),

                            auditoria
                                    .getAccion(),

                            auditoria
                                    .getDescripcion(),

                            auditoria
                                    .getFecha(),

                            auditoria
                                    .getHora()
                    }
            );
        }
    }

    // =====================================================
    // NOMBRE USUARIO
    // =====================================================

    private String obtenerNombreUsuario(
            int idUsuario
    ) {

        return nombresUsuarios.getOrDefault(
                idUsuario,
                "Usuario ID " + idUsuario
        );
    }

    // =====================================================
    // DETALLE DE AUDITORÍA
    // =====================================================

    private void mostrarDetalle() {

        int filaVista =
                tablaAuditoria
                        .getSelectedRow();

        if (
                filaVista < 0
        ) {

            return;
        }

        int fila =
                tablaAuditoria
                        .convertRowIndexToModel(
                                filaVista
                        );

        String detalle =
                "REGISTRO DE AUDITORÍA\n\n"
                        + "ID del registro: "
                        + modeloTabla.getValueAt(
                                fila,
                                0
                        )
                        + "\n\nUsuario responsable: "
                        + modeloTabla.getValueAt(
                                fila,
                                1
                        )
                        + "\n\nAcción ejecutada: "
                        + modeloTabla.getValueAt(
                                fila,
                                2
                        )
                        + "\n\nDescripción:\n"
                        + modeloTabla.getValueAt(
                                fila,
                                3
                        )
                        + "\n\nFecha: "
                        + modeloTabla.getValueAt(
                                fila,
                                4
                        )
                        + "\nHora: "
                        + modeloTabla.getValueAt(
                                fila,
                                5
                        )
                        + "\n\n"
                        + "Este registro es informativo "
                        + "y de solo lectura.";

        JTextArea areaDetalle =
                new JTextArea(
                        detalle
                );

        areaDetalle.setEditable(
                false
        );

        areaDetalle.setLineWrap(
                true
        );

        areaDetalle.setWrapStyleWord(
                true
        );

        areaDetalle.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        areaDetalle.setBackground(
                new Color(
                        248,
                        249,
                        251
                )
        );

        areaDetalle.setBorder(
                new EmptyBorder(
                        10,
                        10,
                        10,
                        10
                )
        );

        JScrollPane scrollDetalle =
                new JScrollPane(
                        areaDetalle
                );

        scrollDetalle.setPreferredSize(
                new Dimension(
                        520,
                        330
                )
        );

        JOptionPane.showMessageDialog(
                this,
                scrollDetalle,
                "Detalle del registro de auditoría",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =====================================================
    // LIMPIAR FILTROS
    // =====================================================

    private void limpiarFiltros() {

        if (
                cmbUsuario.getItemCount()
                        > 0
        ) {

            cmbUsuario.setSelectedIndex(
                    0
            );
        }

        txtAccion.setText("");

        txtFecha.setText("");

        cargarAuditorias(
                auditoriaDAO.listar()
        );
    }
}