package unostiff;

import java.io.*;
import java.net.*;
import java.util.*;
import GUI.MainMenuUI;
import java.io.IOException;
import java.net.ServerSocket;

public class Server extends Thread {

    public static Vector<Usser> usuarios = new Vector();

    public static void main(String args[]) {
        ServerSocket entrySocket = null;

        try {
            entrySocket = new ServerSocket(8000);
            System.out.println("El servidor se inicio correctamente.....");
            MainMenuUI mainMenu = new MainMenuUI();
            mainMenu.setVisible(true);
        } catch (IOException ioe) {
            System.out.println("Comunicación rechazada." + ioe);
            System.exit(1);
        }
        while (true) {
            try {
                Socket newEntrySocket = entrySocket.accept();
                DataInputStream readingFlow = new DataInputStream(new BufferedInputStream(newEntrySocket.getInputStream()));
                String name = readingFlow.readUTF();
                System.out.println("A entrado a jugar: " + name);

                Flow flow = new Flow(newEntrySocket, name, createDeck());

                flow.start();
            } catch (IOException ioe) {
                System.out.println("Error: " + ioe);
            }
        }
    }

    private static List<Card> createDeck() {
        List<Card> mazo = new ArrayList<>();

        // Colores disponibles en UNO
        String[] colores = {"Rojo", "Verde", "Azul", "Amarillo"};

        // Crear cartas numéricas (0-9) para cada color
        for (String color : colores) {
            // Carta 0 (solo una por color)
            mazo.add(new Card(color, "0"));

            // Cartas del 1 al 9 (dos por cada número y color)
            for (int i = 1; i <= 9; i++) {
                mazo.add(new Card(color, String.valueOf(i)));
                mazo.add(new Card(color, String.valueOf(i)));
            }

            // Cartas especiales (Saltar, Reversa, Robar dos) (dos por cada color)
            mazo.add(new Card(color, "Saltar"));
            mazo.add(new Card(color, "Reversa"));
            mazo.add(new Card(color, "Reversa"));
            mazo.add(new Card(color, "Robar dos"));
            mazo.add(new Card(color, "Robar dos"));
        }

        // Cartas Comodín (Comodín y Comodín Robar cuatro) (4 de cada)
        for (int i = 0; i < 4; i++) {
            mazo.add(new Card("Comodín", "Comodín"));
            mazo.add(new Card("Comodín", "Robar cuatro"));
        }

        // Barajar el mazo antes de devolverlo
        Collections.shuffle(mazo);

        return mazo;
    }

}
