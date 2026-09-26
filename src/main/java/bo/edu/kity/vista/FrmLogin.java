package bo.edu.kity.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import bo.edu.kity.dao.UsuarioDAO;
import bo.edu.kity.modelo.Usuario;
import bo.edu.kity.servicio.AuditoriaServicio;

public class FrmLogin extends JFrame {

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

    private static final Color COLOR_BOTON =
            new Color(35, 45, 65);

    private static final Color COLOR_BOTON_TEXTO =
            Color.WHITE;

    // =====================================================
    // COMPONENTES
    // =====================================================

    private final JTextField txtUsuario;
    private final JPasswordField txtContrasena;

    private final JButton btnIngresar;
    private final JButton btnSalir;

    private final JCheckBox chkMostrarContrasena;

    // =====================================================
    // DAO Y SERVICIO
    // =====================================================

    private final UsuarioDAO usuarioDAO;

    private final AuditoriaServicio auditoriaServicio;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public FrmLogin() {

        usuarioDAO =
                new UsuarioDAO();

        auditoriaServicio =
                new AuditoriaServicio();

        setTitle(
                "Sistema de Gestión de Préstamos KITY - Inicio de sesión"
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setSize(
                520,
                560
        );

        setMinimumSize(
                new Dimension(
                        520,
                        560
                )
        );

        setLocationRelativeTo(
                null
        );

        setResizable(
                false
        );

        // =================================================
        // CAMPOS
        // =================================================

        txtUsuario =
                new JTextField(20);

        txtContrasena =
                new JPasswordField(20);

        txtUsuario.setPreferredSize(
                new Dimension(
                        280,
                        34
                )
        );

        txtContrasena.setPreferredSize(
                new Dimension(
                        280,
                        34
                )
        );

        // =================================================
        // BOTONES
        // =================================================

        btnIngresar =
                new JButton(
                        "Iniciar sesión"
                );

        btnSalir =
                new JButton(
                        "Salir"
                );

        configurarBotonPrincipal(
                btnIngresar
        );

        configurarBotonSecundario(
                btnSalir
        );

        // =================================================
        // MOSTRAR CONTRASEÑA
        // =================================================

        chkMostrarContrasena =
                new JCheckBox(
                        "Mostrar contraseña"
                );

        chkMostrarContrasena.setOpaque(
                false
        );

        chkMostrarContrasena.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        construirInterfaz();

        configurarEventos();

        getRootPane().setDefaultButton(
                btnIngresar
        );

        txtUsuario.requestFocus();
    }

    // =====================================================
    // INTERFAZ
    // =====================================================

    private void construirInterfaz() {

        JPanel panelPrincipal =
                new JPanel(
                        new BorderLayout()
                );

        panelPrincipal.setBackground(
                COLOR_FONDO
        );

        panelPrincipal.setBorder(
                new EmptyBorder(
                        25,
                        35,
                        25,
                        35
                )
        );

        // =================================================
        // TARJETA CENTRAL
        // =================================================

        JPanel tarjeta =
                new JPanel(
                        new GridBagLayout()
                );

        tarjeta.setBackground(
                COLOR_PANEL
        );

        tarjeta.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                COLOR_BORDE
                        ),
                        new EmptyBorder(
                                25,
                                30,
                                25,
                                30
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        7,
                        5,
                        7,
                        5
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        // =================================================
        // LOGO
        // =================================================

        JLabel lblLogo =
                crearLogo();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor =
                GridBagConstraints.CENTER;

        tarjeta.add(
                lblLogo,
                gbc
        );

        // =================================================
        // TÍTULO
        // =================================================

        JLabel lblTitulo =
                new JLabel(
                        "SISTEMA DE GESTIÓN DE PRÉSTAMOS KITY",
                        SwingConstants.CENTER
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

        gbc.gridy = 1;

        tarjeta.add(
                lblTitulo,
                gbc
        );

        // =================================================
        // SUBTÍTULO
        // =================================================

        JLabel lblSubtitulo =
                new JLabel(
                        "Acceso al sistema",
                        SwingConstants.CENTER
                );

        lblSubtitulo.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        lblSubtitulo.setForeground(
                COLOR_SUBTITULO
        );

        gbc.gridy = 2;

        tarjeta.add(
                lblSubtitulo,
                gbc
        );

        gbc.gridwidth = 1;

        // =================================================
        // USUARIO
        // =================================================

        JLabel lblUsuario =
                crearLabel(
                        "Usuario:"
                );

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;

        tarjeta.add(
                lblUsuario,
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1;

        tarjeta.add(
                txtUsuario,
                gbc
        );

        // =================================================
        // CONTRASEÑA
        // =================================================

        JLabel lblContrasena =
                crearLabel(
                        "Contraseña:"
                );

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;

        tarjeta.add(
                lblContrasena,
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1;

        tarjeta.add(
                txtContrasena,
                gbc
        );

        // =================================================
        // MOSTRAR CONTRASEÑA
        // =================================================

        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.weightx = 1;

        tarjeta.add(
                chkMostrarContrasena,
                gbc
        );

        // =================================================
        // BOTÓN INGRESAR
        // =================================================

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;

        tarjeta.add(
                btnIngresar,
                gbc
        );

        // =================================================
        // BOTÓN SALIR
        // =================================================

        gbc.gridy = 7;

        tarjeta.add(
                btnSalir,
                gbc
        );

        // =================================================
        // TEXTO INFERIOR
        // =================================================

        JLabel lblPie =
                new JLabel(
                        "Ingrese sus credenciales para continuar.",
                        SwingConstants.CENTER
                );

        lblPie.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        11
                )
        );

        lblPie.setForeground(
                COLOR_SUBTITULO
        );

        gbc.gridy = 8;

        tarjeta.add(
                lblPie,
                gbc
        );

        panelPrincipal.add(
                tarjeta,
                BorderLayout.CENTER
        );

        setContentPane(
                panelPrincipal
        );
    }

    // =====================================================
    // LOGO
    // =====================================================

    private JLabel crearLogo() {

        JLabel lblLogo =
                new JLabel();

        lblLogo.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        lblLogo.setPreferredSize(
                new Dimension(
                        150,
                        120
                )
        );

        URL urlLogo =
                getClass()
                        .getResource(
                                "/imagenes/logo.png"
                        );

        if (urlLogo != null) {

            ImageIcon iconoOriginal =
                    new ImageIcon(
                            urlLogo
                    );

            Image imagenEscalada =
                    iconoOriginal
                            .getImage()
                            .getScaledInstance(
                                    140,
                                    110,
                                    Image.SCALE_SMOOTH
                            );

            lblLogo.setIcon(
                    new ImageIcon(
                            imagenEscalada
                    )
            );

        } else {

            lblLogo.setText(
                    "KITY"
            );

            lblLogo.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            40
                    )
            );

            lblLogo.setForeground(
                    COLOR_TITULO
            );
        }

        return lblLogo;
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
    // BOTÓN PRINCIPAL
    // =====================================================

    private void configurarBotonPrincipal(
            JButton boton
    ) {

        boton.setPreferredSize(
                new Dimension(
                        280,
                        38
                )
        );

        boton.setBackground(
                COLOR_BOTON
        );

        boton.setForeground(
                COLOR_BOTON_TEXTO
        );

        boton.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        13
                )
        );

        boton.setFocusPainted(
                false
        );

        boton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );
    }

    // =====================================================
    // BOTÓN SECUNDARIO
    // =====================================================

    private void configurarBotonSecundario(
            JButton boton
    ) {

        boton.setPreferredSize(
                new Dimension(
                        280,
                        36
                )
        );

        boton.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        boton.setFocusPainted(
                false
        );

        boton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );
    }

    // =====================================================
    // EVENTOS
    // =====================================================

    private void configurarEventos() {

        btnIngresar.addActionListener(
                e -> iniciarSesion()
        );

        btnSalir.addActionListener(
                e -> cerrarAplicacion()
        );

        chkMostrarContrasena.addActionListener(
                e -> cambiarVisibilidadContrasena()
        );

        txtContrasena.addActionListener(
                e -> iniciarSesion()
        );
    }

    // =====================================================
    // MOSTRAR / OCULTAR CONTRASEÑA
    // =====================================================

    private void cambiarVisibilidadContrasena() {

        if (
                chkMostrarContrasena
                        .isSelected()
        ) {

            txtContrasena.setEchoChar(
                    (char) 0
            );

        } else {

            txtContrasena.setEchoChar(
                    '•'
            );
        }
    }

    // =====================================================
    // INICIAR SESIÓN
    // =====================================================

    private void iniciarSesion() {

        String nombreUsuario =
                txtUsuario
                        .getText()
                        .trim();

        String contrasena =
                new String(
                        txtContrasena
                                .getPassword()
                );

        if (
                nombreUsuario.isBlank()
                || contrasena.isBlank()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe ingresar el usuario "
                            + "y la contraseña.",
                    "Campos obligatorios",
                    JOptionPane.WARNING_MESSAGE
            );

            if (
                    nombreUsuario.isBlank()
            ) {

                txtUsuario.requestFocus();

            } else {

                txtContrasena.requestFocus();
            }

            return;
        }

        Usuario usuarioAutenticado =
                usuarioDAO.autenticar(
                        nombreUsuario,
                        contrasena
                );

        if (
                usuarioAutenticado != null
        ) {

            auditoriaServicio.registrar(
                    usuarioAutenticado
                            .getIdUsuario(),
                    "LOGIN",
                    "Inicio de sesión correcto "
                            + "del usuario "
                            + usuarioAutenticado
                                    .getUsuario()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Bienvenido, "
                            + usuarioAutenticado
                                    .obtenerNombreCompleto(),
                    "Acceso correcto",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

            FrmPrincipal frmPrincipal =
                    new FrmPrincipal(
                            usuarioAutenticado
                    );

            frmPrincipal.setVisible(
                    true
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario o contraseña incorrectos.",
                    "Acceso denegado",
                    JOptionPane.ERROR_MESSAGE
            );

            txtContrasena.setText("");

            txtContrasena.requestFocus();
        }
    }

    // =====================================================
    // SALIR
    // =====================================================

    private void cerrarAplicacion() {

        int respuesta =
                JOptionPane.showConfirmDialog(
                        this,
                        "¿Desea salir del sistema?",
                        "Salir",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                respuesta
                        == JOptionPane.YES_OPTION
        ) {

            System.exit(
                    0
            );
        }
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> new FrmLogin()
                        .setVisible(
                                true
                        )
        );
    }
}