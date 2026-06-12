package vallegrande.edu.pe.sistemalogin.view;

import vallegrande.edu.pe.sistemalogin.controller.UsuarioController;
import vallegrande.edu.pe.sistemalogin.model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginView extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JLabel lblMensaje;

    private final UsuarioController usuarioController = new UsuarioController();

    public LoginView() {
        initUI();
    }

    private void initUI() {
        setTitle("ValleTech - Sistema Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 320);
        setLocationRelativeTo(null);
        setResizable(false);

        // ── Panel principal ──────────────────────────────────────────────────────
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        setContentPane(panel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ── Título ───────────────────────────────────────────────────────────────
        JLabel lblTitulo = new JLabel("ValleTech", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(33, 97, 140));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        JLabel lblSub = new JLabel("Iniciar Sesión", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(Color.GRAY);
        gbc.gridy = 1;
        panel.add(lblSub, gbc);

        // ── Usuario ──────────────────────────────────────────────────────────────
        gbc.gridwidth = 1; gbc.gridy = 2; gbc.gridx = 0;
        panel.add(new JLabel("Usuario:"), gbc);

        txtUsuario = new JTextField(16);
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        gbc.gridx = 1;
        panel.add(txtUsuario, gbc);

        // ── Contraseña ───────────────────────────────────────────────────────────
        gbc.gridy = 3; gbc.gridx = 0;
        panel.add(new JLabel("Contraseña:"), gbc);

        txtPassword = new JPasswordField(16);
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        // ── Botón ────────────────────────────────────────────────────────────────
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(33, 97, 140));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setOpaque(true);
        btnIngresar.setBorderPainted(false);
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        panel.add(btnIngresar, gbc);

        // ── Mensaje ──────────────────────────────────────────────────────────────
        lblMensaje = new JLabel("", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridy = 5;
        panel.add(lblMensaje, gbc);

        // ── Acciones ─────────────────────────────────────────────────────────────
        btnIngresar.addActionListener(e -> validarLogin());
        txtPassword.addActionListener(e -> validarLogin());
    }

    private void validarLogin() {
        String user = txtUsuario.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            mostrarMensaje("Complete todos los campos.", Color.ORANGE);
            return;
        }

        Usuario u = usuarioController.login(user, pass);
        if (u != null) {
            mostrarMensaje("Acceso correcto. Bienvenido, " + u.getUsername(), new Color(39, 174, 96));
            Timer t = new Timer(800, ev -> {
                dispose();
                new DashboardView().setVisible(true);
            });
            t.setRepeats(false);
            t.start();
        } else {
            mostrarMensaje("Usuario o contraseña incorrectos.", Color.RED);
            txtPassword.setText("");
        }
    }

    private void mostrarMensaje(String msg, Color color) {
        lblMensaje.setText(msg);
        lblMensaje.setForeground(color);
    }
}
