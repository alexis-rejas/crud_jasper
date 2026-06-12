package vallegrande.edu.pe.sistemalogin.view;

import vallegrande.edu.pe.sistemalogin.controller.ProductoController;
import vallegrande.edu.pe.sistemalogin.model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductoView extends JFrame {

    // ── Campos del formulario ─────────────────────────────────────────────────
    private JTextField txtId, txtNombre, txtCategoria, txtPrecio, txtStock, txtBuscar;

    // ── Tabla ─────────────────────────────────────────────────────────────────
    private JTable tabla;
    private DefaultTableModel modelo;

    // ── Botones ───────────────────────────────────────────────────────────────
    private JButton btnRegistrar, btnModificar, btnEliminar, btnLimpiar, btnBuscar, btnVolver;

    private final ProductoController controller = new ProductoController();

    public ProductoView() {
        initUI();
        cargarTabla(controller.listar());
    }

    private void initUI() {
        setTitle("ValleTech - Gestión de Productos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 580);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(new Color(245, 245, 250));
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setContentPane(main);

        // ── Título ────────────────────────────────────────────────────────────
        JLabel lblTitulo = new JLabel("Gestión de Productos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(33, 97, 140));
        main.add(lblTitulo, BorderLayout.NORTH);

        // ── Formulario ────────────────────────────────────────────────────────
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId        = campoSoloLectura();
        txtNombre    = new JTextField(15);
        txtCategoria = new JTextField(15);
        txtPrecio    = new JTextField(15);
        txtStock     = new JTextField(15);

        agregarCampo(formPanel, gbc, "ID:",        txtId,        0, 0);
        agregarCampo(formPanel, gbc, "Nombre:",    txtNombre,    0, 1);
        agregarCampo(formPanel, gbc, "Categoría:", txtCategoria, 2, 0);
        agregarCampo(formPanel, gbc, "Precio:",    txtPrecio,    2, 1);
        agregarCampo(formPanel, gbc, "Stock:",     txtStock,     4, 0);

        main.add(formPanel, BorderLayout.WEST);

        // ── Panel derecho: búsqueda + tabla ───────────────────────────────────
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setBackground(new Color(245, 245, 250));

        // Búsqueda
        JPanel buscarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        buscarPanel.setBackground(new Color(245, 245, 250));
        txtBuscar = new JTextField(20);
        btnBuscar = boton("Buscar", new Color(52, 152, 219));
        buscarPanel.add(new JLabel("Buscar:"));
        buscarPanel.add(txtBuscar);
        buscarPanel.add(btnBuscar);
        rightPanel.add(buscarPanel, BorderLayout.NORTH);

        // Tabla
        String[] columnas = {"ID", "Nombre", "Categoría", "Precio", "Stock"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.setRowHeight(24);
        tabla.getSelectionModel().addListSelectionListener(e -> seleccionarFila());

        rightPanel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        main.add(rightPanel, BorderLayout.CENTER);

        // ── Botones CRUD ─────────────────────────────────────────────────────
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnPanel.setBackground(new Color(245, 245, 250));

        btnRegistrar = boton("Registrar",  new Color(39, 174, 96));
        btnModificar = boton("Modificar",  new Color(243, 156, 18));
        btnEliminar  = boton("Eliminar",   new Color(192, 57, 43));
        btnLimpiar   = boton("Limpiar",    new Color(127, 140, 141));
        btnVolver    = boton("← Volver",   new Color(33, 97, 140));

        btnPanel.add(btnRegistrar);
        btnPanel.add(btnModificar);
        btnPanel.add(btnEliminar);
        btnPanel.add(btnLimpiar);
        btnPanel.add(btnVolver);
        main.add(btnPanel, BorderLayout.SOUTH);

        // ── Listeners ────────────────────────────────────────────────────────
        btnRegistrar.addActionListener(e -> registrar());
        btnModificar.addActionListener(e -> modificar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());
        btnBuscar.addActionListener(e -> buscar());
        btnVolver.addActionListener(e -> { dispose(); new DashboardView().setVisible(true); });
        txtBuscar.addActionListener(e -> buscar());
    }

    // ── Operaciones CRUD ──────────────────────────────────────────────────────

    private void registrar() {
        if (!validarCampos()) return;
        Producto p = obtenerProductoFormulario();
        if (controller.registrar(p)) {
            JOptionPane.showMessageDialog(this, "Producto registrado correctamente.");
            limpiar();
            cargarTabla(controller.listar());
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla.");
            return;
        }
        if (!validarCampos()) return;
        Producto p = obtenerProductoFormulario();
        p.setId(Integer.parseInt(txtId.getText()));
        if (controller.modificar(p)) {
            JOptionPane.showMessageDialog(this, "Producto modificado correctamente.");
            limpiar();
            cargarTabla(controller.listar());
        } else {
            JOptionPane.showMessageDialog(this, "Error al modificar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this, "¿Eliminar el producto seleccionado?", "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.eliminar(Integer.parseInt(txtId.getText()))) {
                JOptionPane.showMessageDialog(this, "Producto eliminado.");
                limpiar();
                cargarTabla(controller.listar());
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void buscar() {
        String texto = txtBuscar.getText().trim();
        List<Producto> resultado = texto.isEmpty()
                ? controller.listar()
                : controller.buscar(texto);
        cargarTabla(resultado);
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private void cargarTabla(List<Producto> lista) {
        modelo.setRowCount(0);
        for (Producto p : lista) {
            modelo.addRow(new Object[]{
                    p.getId(), p.getNombre(), p.getCategoria(),
                    String.format("%.2f", p.getPrecio()), p.getStock()
            });
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        txtId.setText(modelo.getValueAt(fila, 0).toString());
        txtNombre.setText(modelo.getValueAt(fila, 1).toString());
        txtCategoria.setText(modelo.getValueAt(fila, 2).toString());
        txtPrecio.setText(modelo.getValueAt(fila, 3).toString());
        txtStock.setText(modelo.getValueAt(fila, 4).toString());
    }

    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty() ||
                txtCategoria.getText().trim().isEmpty() ||
                txtPrecio.getText().trim().isEmpty() ||
                txtStock.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return false;
        }
        try {
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            if (precio < 0 || stock < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio y Stock deben ser números positivos.");
            return false;
        }
        return true;
    }

    private Producto obtenerProductoFormulario() {
        return new Producto(
                txtNombre.getText().trim(),
                txtCategoria.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtStock.getText().trim())
        );
    }

    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtCategoria.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtBuscar.setText("");
        tabla.clearSelection();
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc,
                              String label, JTextField campo, int x, int y) {
        gbc.gridx = x; gbc.gridy = y;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = x + 1;
        panel.add(campo, gbc);
    }

    private JTextField campoSoloLectura() {
        JTextField tf = new JTextField(15);
        tf.setEditable(false);
        tf.setBackground(new Color(230, 230, 230));
        return tf;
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
