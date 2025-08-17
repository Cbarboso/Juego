
package elieser.juego;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class Juego {
    String nombreJuego;
    static int totalJuegosJugados = 0;

    public Juego(String nombre) {
        this.nombreJuego = nombre;
        totalJuegosJugados++;
        System.out.println("El juego '" + nombreJuego + "' ha comenzado.");
        System.out.println("Juegos jugados hasta ahora: " + totalJuegosJugados);
    }

    public void terminarJuego() {
        System.out.println("El juego '" + nombreJuego + "' ha terminado.");
    }

    public static void main(String[] args) {
        Scanner jueguito = new Scanner(System.in); 
        boolean usarJOptionPane = false;

        String respuesta = JOptionPane.showInputDialog("¿Quieres usar ventanas emergentes (JOptionPane)? Responde sí o no:");
        if (respuesta != null && respuesta.equalsIgnoreCase("si")) {
            usarJOptionPane = true;
        }

        Juego juego1, juego2, juego3;
        if (usarJOptionPane) {
            String nombre1 = JOptionPane.showInputDialog("Ingresa el nombre del primer juego:");
            String nombre2 = JOptionPane.showInputDialog("Ingresa el nombre del segundo juego:");
            String nombre3 = JOptionPane.showInputDialog("Ingresa el nombre del tercer juego:");
            juego1 = new Juego(nombre1);
            juego2 = new Juego(nombre2);
            juego3 = new Juego(nombre3);
        } else {
            System.out.print("Ingresa el nombre del primer juego: ");
            String nombre1 = jueguito.nextLine();
            System.out.print("Ingresa el nombre del segundo juego: ");
            String nombre2 = jueguito.nextLine();
            System.out.print("Ingresa el nombre del tercer juego: ");
            String nombre3 = jueguito.nextLine();
            juego1 = new Juego(nombre1);
            juego2 = new Juego(nombre2);
            juego3 = new Juego(nombre3);
        }

        if (usarJOptionPane) {
            JOptionPane.showMessageDialog(null, "Terminando los juegos...");
        } else {
            System.out.println("Terminando los juegos...");
        }
        juego1.terminarJuego();
        juego2.terminarJuego();
        juego3.terminarJuego();

        if (usarJOptionPane) {
            JOptionPane.showMessageDialog(null, "Total de juegos jugados: " + totalJuegosJugados);
        } else {
            System.out.println("Total de juegos jugados: " + totalJuegosJugados);
        }

        jueguito.close();
    }
}
