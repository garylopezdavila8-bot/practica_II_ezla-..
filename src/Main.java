import controlador.HospitalControlador;
import vista.HospitalVista;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciamos la ventana (Vista)
        HospitalVista vista = new HospitalVista();
        
        // 2. Instanciamos el controlador y le pasamos la vista
        // El controlador se encarga de conectar la vista con el servicio
        new HospitalControlador(vista);
        
        // 3. Hacemos visible la interfaz
        vista.setVisible(true);
        
        // Mensaje opcional en consola para saber que todo arrancó bien
        System.out.println("Cliente Java ejecutándose correctamente...");
    }
}