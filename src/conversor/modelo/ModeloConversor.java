package conversor.modelo;

public class ModeloConversor {
    private double temp;
    private String opcion;

    public double convertir(double temperatura, String opcion) {
        if (opcion.equals("1")) {
            return (temperatura * 9.0 / 5.0) + 32; // °C a °F
        } else {
            return (temperatura - 32) * 5.0 / 9.0; // °F a °C
        }
    }
}
