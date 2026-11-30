package conversor.vista;

import conversor.controlador.ControladorConversor;
import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class VistaConsola {
    private ControladorConversor controlador;
    private Scanner teclado;

    public VistaConsola(ControladorConversor controlador, Scanner teclado) {
        this.controlador = controlador;
        this.teclado = teclado;
    }

    public void iniciar() {
        while(true) {
            System.out.println("1. Convertir °C a °F\n2. Convertir °F a °C\n0. Salir");

            if (!teclado.hasNextLine()) {
                return;
            }
            String opt = teclado.nextLine().trim();

            if(opt.equals("0")) {
                return;
            } else if(opt.equals("1") || opt.equals("2")) {
                System.out.println("Ingrese la temperatura: ");
                if (!teclado.hasNextLine()) {
                    return;
                }
                String temperatura = teclado.nextLine().trim();
                System.out.println("DEBUG: @@@@ Llegue aqui @@@@");
                controlador.recibirDatos(opt, temperatura, this);
            } else {
                System.out.println("Escoge una opción válida.");
            }
        }
    }

    public void mostrarResultado(double temperatura) {
        System.out.println("Su cálculo es: " + temperatura);
    }
}
