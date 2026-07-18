package juego;

import javax.swing.*;
import java.net.URL;

public class Main {
    public static void main(String[] args) {
        Juego partida = new Juego();
        String[] preguntas = { "es mujer?", "usa lentes?", "tiene los ojos cerrados?", "se le ven los dientes?" };
        int seguirJugando = 1;

        while (seguirJugando == 1) {
            Personaje personajeSecreto = partida.elegirPersonajeSecreto();
            boolean finalizado = false;

            System.out.println("Personaje secreto: " + personajeSecreto.getNombre());

            JOptionPane.showMessageDialog(null,
                    "Bienvenidos al juego de Quien es Quien\nTenes hasta 3 pistas antes de arriesgar el personaje o perdiste!!!\n Mucha suerte",
                    "Juego de Quien es Quien", JOptionPane.INFORMATION_MESSAGE,
                    obtenerIcono("/img/reglas.gif"));

            for (int i = 0; i < 3 && !finalizado; i++) {
                String input = (String) JOptionPane.showInputDialog(null,
                        "Intento " + (i + 1) + " de 3.\nIngrese número para obtener pista:\n" +
                                "0 - ¿Es mujer?\n" +
                                "1 - ¿Usa lentes o antifaz?\n" +
                                "2 - ¿Tiene los ojos cerrados?\n" +
                                "3 - ¿Se le ven los dientes?\n" +
                                "4 - Quiero arriesgar personaje directamente",
                        "Juego de Quién es Quién", JOptionPane.INFORMATION_MESSAGE,
                        obtenerIcono("/img/tablero.jpg"), null, null);

                if (input == null) {
                    finalizado = true;
                    seguirJugando = 0;
                    break;
                }

                int opcion;
                try {
                    opcion = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido del 0 al 4.");
                    i--;
                    continue;
                }

                if (opcion == 4) {
                    String intentoDirecto = (String) JOptionPane.showInputDialog(null,
                            "Arriesgar nombre del personaje:",
                            "Arriesgar", JOptionPane.INFORMATION_MESSAGE,
                            obtenerIcono("/img/reglas.gif"), null, null);

                    evaluarRespuesta(intentoDirecto, personajeSecreto);
                    finalizado = true;
                } else if (opcion >= 0 && opcion <= 3) {
                    String respuestaContestada = partida.obtenerRespuesta(personajeSecreto, opcion);
                    JOptionPane.showMessageDialog(null,
                            "la pregunta seleccionada es: " + preguntas[opcion] + " la respuesta es: " + respuestaContestada,
                            "Pensemos", JOptionPane.INFORMATION_MESSAGE, obtenerIcono("/img/respuestas.jpg"));
                } else {
                    JOptionPane.showMessageDialog(null, "error al ingresar respuesta");
                    i--;
                }

                if (i == 2 && !finalizado) {
                    String intentoFinal = (String) JOptionPane.showInputDialog(null,
                            "Arriesta el personaje!!! ",
                            "Juego de quien es quien", JOptionPane.INFORMATION_MESSAGE,
                            obtenerIcono("/img/tablero.jpg"), null, null);

                    evaluarRespuesta(intentoFinal, personajeSecreto);
                    finalizado = true;
                }
            }

            if (finalizado) {
                String volver = (String) JOptionPane.showInputDialog(null,
                        "¿Desea seguir jugando?\nIngrese 0 para NO\nIngrese 1 para SI",
                        "Fin de la partida", JOptionPane.INFORMATION_MESSAGE,
                        obtenerIcono("/img/ganaste.gif"), null, null);

                if (volver != null && volver.equals("1")) {
                    seguirJugando = 1;
                } else {
                    seguirJugando = 0;
                }
            }
        }
    }

    private static void evaluarRespuesta(String intento, Personaje secreto) {
        if (intento != null && intento.trim().equalsIgnoreCase(secreto.getNombre())) {
            JOptionPane.showMessageDialog(null, "Ganaste!!!!", "Finalizaste", JOptionPane.INFORMATION_MESSAGE, obtenerIcono("/img/ganaste.gif"));
        } else {
            JOptionPane.showMessageDialog(null, "Perdiste!!!! El personaje era: " + secreto.getNombre(), "Finalizaste", JOptionPane.INFORMATION_MESSAGE, obtenerIcono("/img/gameover.gif"));
        }
    }

    private static ImageIcon obtenerIcono(String ruta) {
        URL url = Main.class.getResource(ruta);
        if (url != null) {
            return new ImageIcon(url);
        } else {
            System.out.println("No se encontró la imagen en: " + ruta);
            return null;
        }
    }
}