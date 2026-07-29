package Socio;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaSocio extends JFrame {
    private JTextField txtNombre, txtCorreo, txtTelefono;
    private JButton btnGuardar, btnListar;
    private JTable tablaSocios;
    private DefaultTableModel modelo;
    private SocioDAO socioDAO;

    public VentanaSocio() {
        socioDAO = new SocioDAO();
        setTitle("Gestión de Socios");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        txtNombre = new JTextField(15);
        txtCorreo = new JTextField(15);
        txtTelefono = new JTextField(15);
        btnGuardar = new JButton("Guardar");
        btnListar = new JButton("Actualizar");

        modelo = new DefaultTableModel(new Object[]{"ID", "Nombre", "Correo", "Teléfono"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaSocios = new JTable(modelo);

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 5, 5));
        panelFormulario.add(new JLabel("Nombre:")); panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Correo:")); panelFormulario.add(txtCorreo);
        panelFormulario.add(new JLabel("Teléfono:")); panelFormulario.add(txtTelefono);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnGuardar); panelBotones.add(btnListar);

        add(panelFormulario, BorderLayout.NORTH);
        add(new JScrollPane(tablaSocios), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarSocio());
        btnListar.addActionListener(e -> listarSocios());
        listarSocios();
    }

    private void guardarSocio() {
        String nombre = txtNombre.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return;
        }

        if (socioDAO.registrar(new Socio(nombre, correo, telefono))) {
            JOptionPane.showMessageDialog(this, "Socio registrado.");
            txtNombre.setText(""); txtCorreo.setText(""); txtTelefono.setText("");
            listarSocios();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar.");
        }
    }

    private void listarSocios() {
        modelo.setRowCount(0);
        List<Socio> socios = socioDAO.listar();
        for (Socio s : socios) {
            modelo.addRow(new Object[]{s.getId(), s.getNombre(), s.getCorreo(), s.getTelefono()});
        }
    }
}