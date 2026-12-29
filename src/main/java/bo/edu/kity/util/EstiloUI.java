package bo.edu.kity.util;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import com.formdev.flatlaf.FlatLightLaf;

public class EstiloUI {

    // =====================================================
    // PALETA CORPORATIVA KITY
    // =====================================================

    public static final Color FONDO = new Color(245, 247, 250);
    public static final Color PANEL = Color.WHITE;
    public static final Color PRIMARIO = new Color(30, 58, 138);       // Azul marino
    public static final Color PRIMARIO_OSCURO = new Color(55, 88, 104);
    public static final Color SECUNDARIO = new Color(71, 85, 105);     // Gris pizarra
    public static final Color EXITO = new Color(22, 163, 74);          // Verde
    public static final Color PELIGRO = new Color(220, 38, 38);        // Rojo
    public static final Color ADVERTENCIA = new Color(217, 119, 6);    // Ámbar
    public static final Color BORDE = new Color(215, 220, 228);
    public static final Color TEXTO_TITULO = new Color(20, 41, 59);
    public static final Color TEXTO_SUBTITULO = new Color(100, 116, 139);
    public static final Color CAMPO_BLOQUEADO = new Color(238, 241, 245);
    public static final Color FILA_CEBRA = new Color(248, 250, 252);

    // =====================================================
    // INICIALIZAR TEMA GLOBAL FLATLAF
    // =====================================================

    public static void aplicarTemaGlobal() {
        try {
            FlatLightLaf.setup();

            // Esquinas redondeadas modernas
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 8);
            UIManager.put("TextComponent.arc", 8);
            UIManager.put("ProgressBar.arc", 8);

            // Mejoras visuales en tablas
            UIManager.put("Table.showHorizontalLines", true);
            UIManager.put("Table.showVerticalLines", false);
            UIManager.put("Table.intercellSpacing", new Dimension(0, 1));
            UIManager.put("Table.selectionBackground", new Color(219, 234, 254));
            UIManager.put("Table.selectionForeground", TEXTO_TITULO);
            UIManager.put("TableHeader.background", new Color(241, 245, 249));
            UIManager.put("TableHeader.foreground", TEXTO_TITULO);
            UIManager.put("TableHeader.font", new Font("SansSerif", Font.BOLD, 12));

            // Mejorar foco de campos
            UIManager.put("Component.focusWidth", 1);
            UIManager.put("Component.focusColor", PRIMARIO);

        } catch (Exception e) {
            System.err.println("No se pudo aplicar FlatLaf: " + e.getMessage());
        }
    }

    // =====================================================
    // ESTILOS DE BOTONES
    // =====================================================

    public static void botonPrimario(JButton boton) {
        boton.setBackground(PRIMARIO);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setFocusPainted(false);
    }

    public static void botonExito(JButton boton) {
        boton.setBackground(EXITO);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setFocusPainted(false);
    }

    public static void botonPeligro(JButton boton) {
        boton.setBackground(PELIGRO);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setFocusPainted(false);
    }

    public static void botonNeutro(JButton boton) {
        boton.setBackground(new Color(226, 232, 240));
        boton.setForeground(TEXTO_TITULO);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 12));
        boton.setFocusPainted(false);
    }

    // =====================================================
    // ESTILO DE CAMPO BLOQUEADO
    // =====================================================

    public static void campoBloqueado(JTextField campo) {
        campo.setEditable(false);
        campo.setBackground(CAMPO_BLOQUEADO);
        campo.setForeground(new Color(71, 85, 105));
    }

    // =====================================================
    // ESTILO DE TABLA CON COLOR POR ESTADO
    // =====================================================

    public static void estilizarTabla(JTable tabla, int columnaEstado) {
        tabla.setRowHeight(30);
        tabla.setFillsViewportHeight(true);
        tabla.setGridColor(new Color(226, 232, 240));

        JTableHeader header = tabla.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 34));

        DefaultTableCellRenderer rendererGeneral = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                setHorizontalAlignment(SwingConstants.CENTER);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : FILA_CEBRA);
                    c.setForeground(TEXTO_TITULO);
                }

                // Colorear texto de la columna estado si aplica
                if (column == columnaEstado && value != null && !isSelected) {
                    String estado = value.toString().trim().toUpperCase();
                    switch (estado) {
                        case "ACTIVO", "DISPONIBLE", "LIBERADA" -> c.setForeground(EXITO);
                        case "VENCIDO", "ANULADO" -> c.setForeground(PELIGRO);
                        case "CANCELADO", "PAGADO" -> c.setForeground(PRIMARIO);
                        case "EMPEÑADA" -> c.setForeground(ADVERTENCIA);
                        default -> c.setForeground(TEXTO_TITULO);
                    }
                    setFont(getFont().deriveFont(Font.BOLD));
                } else {
                    setFont(getFont().deriveFont(Font.PLAIN));
                }

                return c;
            }
        };

        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(rendererGeneral);
        }
    }
    // Para ventanas y formularios Swing (JLabel, JFrame)
    public static javax.swing.ImageIcon obtenerLogo(int ancho, int alto) {
        java.net.URL url = EstiloUI.class.getResource("/assets/logo.png");
        if (url == null) {
            System.out.println("No se encontró el logo en /assets/logo.png");
            return null;
        }
        javax.swing.ImageIcon iconoOriginal = new javax.swing.ImageIcon(url);
        java.awt.Image imgEscalada = iconoOriginal.getImage().getScaledInstance(
                ancho, alto, java.awt.Image.SCALE_SMOOTH
        );
        return new javax.swing.ImageIcon(imgEscalada);
    }

    // Para ícono de la ventana (barra de título / barra de tareas)
    public static java.awt.Image obtenerImagenIcono() {
        java.net.URL url = EstiloUI.class.getResource("/assets/logo.png");
        if (url == null) {
            return null;
        }
        return new javax.swing.ImageIcon(url).getImage();
    }
}