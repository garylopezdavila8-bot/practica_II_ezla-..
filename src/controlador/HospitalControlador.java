package controlador;

import modelo.Hospital;
import modelo.HospitalService;
import vista.HospitalVista;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class HospitalControlador {
    private HospitalVista vista;
    private HospitalService servicio;

    public HospitalControlador(HospitalVista vista) {
        this.vista = vista;
        this.servicio = new HospitalService();
        
        // Asignación de botones CRUD completos
        this.vista.btnGuardar.addActionListener(e -> ejecutarAccion("guardar"));
        this.vista.btnMostrar.addActionListener(e -> cargarTabla());
        this.vista.btnActualizar.addActionListener(e -> ejecutarAccion("actualizar"));
        this.vista.btnEliminar.addActionListener(e -> eliminar());
    }

    private void ejecutarAccion(String tipo) {
        try {
            Hospital h = new Hospital();
            h.setId(Integer.parseInt(vista.txtId.getText()));
            h.setNombre(vista.txtNombre.getText());
            h.setDireccion(vista.txtDireccion.getText());
            h.setTelefono(vista.txtTelefono.getText());
            // Evitamos error convirtiendo capacidad a número
            h.setCapacidad(Integer.parseInt(vista.txtCapacidad.getText()));

            if (tipo.equals("guardar")) servicio.crear(h);
            else servicio.actualizar(h);

            JOptionPane.showMessageDialog(vista, "Operación exitosa");
            cargarTabla();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "ID y Capacidad deben ser números");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error: " + ex.getMessage());
        }
    }

    private void cargarTabla() {
        try {
            List<Hospital> lista = servicio.obtenerTodos();
            DefaultTableModel mod = (DefaultTableModel) vista.tabla.getModel();
            mod.setRowCount(0);
            for (Hospital h : lista) {
                mod.addRow(new Object[]{h.getId(), h.getNombre(), h.getDireccion(), h.getTelefono(), h.getCapacidad()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error al conectar con Render");
        }
    }

    private void eliminar() {
        try {
            int id = Integer.parseInt(vista.txtId.getText());
            servicio.eliminar(id);
            JOptionPane.showMessageDialog(vista, "Eliminado correctamente");
            cargarTabla();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Ingresa un ID válido");
        }
    }
}