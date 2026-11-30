package conversor.vista;

import conversor.controlador.ControladorConversor;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class VistaConversorHomepage extends Application {
    private static ControladorConversor controlador;

    public static void setControlador(ControladorConversor ctrl) {
        controlador = ctrl;
    }

    public static ControladorConversor getControlador() {
        return controlador;
    }

    @Override
    public void start(Stage ventana) throws Exception {
        URL recurso = VistaConversorHomepage.class.getResource("/conversor/vista/ConversorHomepage.fxml");
        if (recurso == null) {
            throw new IllegalStateException("No se encontró el archivo FXML.");
        }

        FXMLLoader cargador = new FXMLLoader(recurso);
        Scene escena = new Scene(cargador.load(), 620, 760);

        ventana.setTitle("Aplicacion - Conversor de Temperatura");
        ventana.setScene(escena);
        ventana.setMinWidth(600);
        ventana.setMinHeight(760);
        ventana.show();
    }

    @FXML
    private void OnGoToConversor(ActionEvent event) throws IOException {
        URL recurso = getClass().getResource("/conversor/vista/VistaConversor.fxml");
        if (recurso == null) {
            throw new IllegalStateException("No se encontró VistaConversor.fxml");
        }

        Scene nuevaEscena = new Scene(new FXMLLoader(recurso).load(), 620, 760);
        Stage ventana = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ventana.setScene(nuevaEscena);
    }
}
