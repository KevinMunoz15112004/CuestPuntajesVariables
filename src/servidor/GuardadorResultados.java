package servidor;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class GuardadorResultados {

    public static void guardar(String ip, int puerto,
                               String pregunta,
                               String respuestaCorrecta,
                               String respuestaUsuario) {

        try (FileWriter fw = new FileWriter("resultados.txt", true);
             PrintWriter pw = new PrintWriter(fw)) {

            pw.println("=================================");
            pw.println("Fecha: " + LocalDateTime.now());
            pw.println("Cliente: " + ip + ":" + puerto);
            pw.println("Pregunta: " + pregunta);
            pw.println("Correcta: " + respuestaCorrecta);
            pw.println("Usuario: " + respuestaUsuario);
            pw.println("=================================");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}