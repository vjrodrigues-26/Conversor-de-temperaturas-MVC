package conversor;

import conversor.controlador.ControladorConversor;
import conversor.modelo.ModeloConversor;
import conversor.vista.VistaConsola;
import conversor.vista.VistaConversorHomepage;
import javafx.application.Application;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        ModeloConversor modelo = new ModeloConversor();
        ControladorConversor controlador = new ControladorConversor(modelo);
        Scanner teclado = new Scanner(System.in);

        while(true) {
            System.out.println("**** CONVERSOR DE TEMPERATURAS ****");
            System.out.println("1. Usar consola\n2. Abrir ventana\n0. Salir");
            System.out.println("Seleccione una opción del menú: ");

            if (!teclado.hasNextLine()) {
                return;
            }
            String opt = teclado.nextLine().trim();

            switch (opt) {
                case "0" -> {
                    System.out.println("Saliendo el programa...");
                    return;
                }
                case "1" -> {
                    VistaConsola vista = new VistaConsola(controlador, teclado); // De todas maneras solo hace una cosa el programa, podría pasar directamente la opción.
                    vista.iniciar();
                }
                case "2" -> {
                    VistaConversorHomepage.setControlador(controlador);
                    Application.launch(VistaConversorHomepage.class, args);
                    //System.out.println("Opción no disponible de momento");
                    return;
                }
                default -> System.out.println("Seleccion una opción correcta.");
            }
        }
    }
}