package conversor.controlador;

import conversor.modelo.ModeloConversor;
import conversor.vista.VistaConsola;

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
}
