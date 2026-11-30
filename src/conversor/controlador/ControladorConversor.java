package conversor.controlador;

import conversor.modelo.ModeloConversor;
import conversor.vista.VistaConsola;
import conversor.vista.VistaConversor;

public class ControladorConversor {
    private ModeloConversor modelo;

    public ControladorConversor(ModeloConversor modelo) {
        this.modelo = modelo;
    }

    public void recibirDatos(String opcion, String temperatura, VistaConsola vista) {
        double temp = Double.parseDouble(temperatura.replace(",", "."));
        double resultado = modelo.convertir(temp, opcion);
        vista.mostrarResultado(resultado);
    }

    public void recibirDatos(String opcion, String temperatura, VistaConversor vista) {
            double temp = Double.parseDouble(temperatura.trim().replace(",", "."));
            double resultado = modelo.convertir(temp, opcion);
            vista.mostrarResultado(resultado);
    }
}
