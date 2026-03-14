package vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HospitalVista extends JFrame {
    public JTextField txtId, txtNombre, txtDireccion, txtTelefono, txtCapacidad;
    public JButton btnGuardar, btnMostrar, btnActualizar, btnEliminar;
    public JTable tabla;
    public DefaultTableModel modeloTabla;

    public HospitalVista() {
        setTitle("UPIIZ - Gestión de Hospitales");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelEntrada = new JPanel(new GridLayout(5, 2, 5, 5));
        panelEntrada.add(new JLabel("ID:"));
        txtId = new JTextField(); panelEntrada.add(txtId);
        panelEntrada.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(); panelEntrada.add(txtNombre);
        panelEntrada.add(new JLabel("Dirección:"));
        txtDireccion = new JTextField(); panelEntrada.add(txtDireccion);
        panelEntrada.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField(); panelEntrada.add(txtTelefono);
        panelEntrada.add(new JLabel("Capacidad:"));
        txtCapacidad = new JTextField(); panelEntrada.add(txtCapacidad);

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Dirección", "Teléfono", "Capacidad"}, 0);
        tabla = new JTable(modeloTabla);
        
        JPanel panelBotones = new JPanel();
        btnGuardar = new JButton("Guardar");
        btnMostrar = new JButton("Mostrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        panelBotones.add(btnGuardar); panelBotones.add(btnMostrar); 
        panelBotones.add(btnActualizar); panelBotones.add(btnEliminar);

        add(panelEntrada, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
    }
}