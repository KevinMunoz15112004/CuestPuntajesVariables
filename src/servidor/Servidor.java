package servidor;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketAddress;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Servidor {

    static class ClientState {
        int indice = 0;
        int puntaje = 0;
    }

    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket(5000);
        System.out.println("Servidor iniciado...");

        List<Cuestionario> preguntas = BancoPreguntas.obtenerPreguntas();
        Map<SocketAddress, ClientState> estados = new HashMap<>();

        byte[] buffer = new byte[1024];

        while (true) {
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            socket.receive(request);

            String msg = new String(request.getData(), 0, request.getLength());
            SocketAddress clientAddr = request.getSocketAddress();

            ClientState state = estados.computeIfAbsent(clientAddr, k -> new ClientState());

            String respuesta = "";

            if (msg.equals("PREGUNTA")) {

                if (state.indice >= preguntas.size()) {

                    int totalMax = preguntas.stream()
                            .mapToInt(Cuestionario::getPuntosCorrecto)
                            .sum();

                    respuesta = "FIN|" + state.puntaje + "|" + totalMax;

                } else {

                    Cuestionario p = preguntas.get(state.indice);

                    respuesta = p.getPregunta() + "|" +
                            p.getA() + "|" +
                            p.getB() + "|" +
                            p.getC() + "|" +
                            p.getD();
                }
            }

            else if (msg.startsWith("RESPUESTA")) {

                String[] partes = msg.split("\\|");
                char seleccion = partes[1].trim().charAt(0);

                Cuestionario p = preguntas.get(state.indice);

                //Guardar datos
                GuardadorResultados.guardar(
                        request.getAddress().getHostAddress(),
                        request.getPort(),
                        p.getPregunta(),
                        p.getTextoOpcion(p.getCorrecta()),
                        p.getTextoOpcion(seleccion)
                );

                if (seleccion == p.getCorrecta()) {
                    state.puntaje += p.getPuntosCorrecto();
                    respuesta = "CORRECTO";
                } else {
                    state.puntaje = Math.max(0, state.puntaje + p.getPuntosIncorrecto());
                    respuesta = "INCORRECTO";
                }

                state.indice++;
            }

            byte[] data = respuesta.getBytes();

            DatagramPacket reply = new DatagramPacket(
                    data,
                    data.length,
                    request.getAddress(),
                    request.getPort()
            );

            socket.send(reply);
        }
    }
}