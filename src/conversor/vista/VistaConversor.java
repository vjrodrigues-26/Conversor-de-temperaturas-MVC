package conversor.vista;

import conversor.controlador.ControladorConversor;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;


public class VistaConversor {
    @FXML private TextField gradosCelsius;
    @FXML private TextField gradosFahrenheit;
    private String opcionActual = "1";

    private void enviarAlControlador(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            limpiarOtroCampo();
            return;
        }

        ControladorConversor controlador = VistaConversorHomepage.getControlador();
        if (controlador != null) {
            controlador.recibirDatos(opcionActual, texto, this);
        }
    }

    public void mostrarResultado(double valorConvertido) {
        String formateado = String.format("%.2f", valorConvertido); // para dos decimales
        if ("1".equals(opcionActual)) {
            gradosFahrenheit.setText(formateado);
        } else {
            gradosCelsius.setText(formateado);
        }
    }

    public void limpiarOtroCampo() {
        if ("1".equals(opcionActual)) {
            gradosFahrenheit.clear();
        } else {
            gradosCelsius.clear();
        }
    }

    @FXML
    private void convertirCelsius() {
        opcionActual = "1";
    }

    @FXML
    private void convertirFahrenheit() {
        opcionActual = "2";
    }

    @FXML
    private void OnCalcular() {
        if ("1".equals(opcionActual)) {
            enviarAlControlador(gradosCelsius.getText());
        } else {
            enviarAlControlador(gradosFahrenheit.getText());
        }
    }

    @FXML
    private void OnSalir() {
        Platform.exit();
    }
}