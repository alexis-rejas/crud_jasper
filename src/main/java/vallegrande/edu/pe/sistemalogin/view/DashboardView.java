package vallegrande.edu.pe.sistemalogin.view;

import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {

    public DashboardView() {
        initUI();
    }

    private void initUI() {
        setTitle("ValleTech - Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(480, 340);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 250));
        setContentPane(panel);

        // ── Header ───────────────────────────────────────────────────────────────
        JLabel lblTitulo = new JLabel("Menú Principal", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(33, 97, 140));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(25, 0, 10, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        // ── Botones ──────────────────────────────────────────────────────────────
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 0, 15));
        centerPanel.setBackground(new Color(245, 245, 250));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));

        JButton btnProductos = crearBoton("📦  Gestión de Productos", new Color(33, 97, 140));
        JButton btnReportes  = crearBoton("📊  Reportes",             new Color(39, 174, 96));
        JButton btnSalir     = crearBoton("🚪  Cerrar Sesión",        new Color(192, 57, 43));

        centerPanel.add(btnProductos);
        centerPanel.add(btnReportes);
        centerPanel.add(btnSalir);
        panel.add(centerPanel, BorderLayout.CENTER);

        // ── Acciones ─────────────────────────────────────────────────────────────
        btnProductos.addActionListener(e -> {
            dispose();
            new ProductoView().setVisible(true);
        });

        btnReportes.addActionListener(e -> {
            dispose();
            new ReporteView().setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this, "¿Desea cerrar sesión?", "Cerrar Sesión",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginView().setVisible(true);
            }
        });
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        return btn;
    }
}
