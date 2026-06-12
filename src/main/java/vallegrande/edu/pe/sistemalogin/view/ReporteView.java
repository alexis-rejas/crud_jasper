package vallegrande.edu.pe.sistemalogin.view;

import vallegrande.edu.pe.sistemalogin.controller.ReporteController;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ReporteView extends JFrame {

    private final ReporteController reporteController = new ReporteController();

    public ReporteView() {
        initUI();
    }

    private void initUI() {
        setTitle("ValleTech - Reportes");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 280);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 250));
        setContentPane(panel);

        // ── Título ────────────────────────────────────────────────────────────
        JLabel lblTitulo = new JLabel("Reportes", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(33, 97, 140));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        panel.add(lblTitulo, BorderLayout.NORTH);

        // ── Botones ───────────────────────────────────────────────────────────
        JPanel center = new JPanel(new GridLayout(3, 1, 0, 12));
        center.setBackground(new Color(245, 245, 250));
        center.setBorder(BorderFactory.createEmptyBorder(15, 60, 15, 60));

        JButton btnVer     = boton("📊  Ver Reporte de Productos", new Color(39, 174, 96));
        JButton btnPDF     = boton("📄  Exportar a PDF",            new Color(192, 57, 43));
        JButton btnVolver  = boton("← Volver al Dashboard",         new Color(33, 97, 140));

        center.add(btnVer);
        center.add(btnPDF);
        center.add(btnVolver);
        panel.add(center, BorderLayout.CENTER);

        // ── Listeners ─────────────────────────────────────────────────────────
        btnVer.addActionListener(e -> verReporte());
        btnPDF.addActionListener(e -> exportarPDF());
        btnVolver.addActionListener(e -> { dispose(); new DashboardView().setVisible(true); });
    }

    private void verReporte() {
        try {
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            reporteController.verReporte();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al generar reporte:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            setCursor(Cursor.getDefaultCursor());
        }
    }

    private void exportarPDF() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar PDF");
        chooser.setSelectedFile(new File("ReporteProductos.pdf"));

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            String ruta = chooser.getSelectedFile().getAbsolutePath();
            if (!ruta.toLowerCase().endsWith(".pdf")) {
                ruta += ".pdf";
            }
            try {
                setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                reporteController.exportarPDF(ruta);
                JOptionPane.showMessageDialog(this,
                        "PDF exportado exitosamente:\n" + ruta,
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error al exportar PDF:\n" + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                setCursor(Cursor.getDefaultCursor());
            }
        }
    }

    private JButton boton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
