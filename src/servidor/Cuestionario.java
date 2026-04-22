package servidor;

public class Cuestionario {

    private String pregunta, a, b, c, d;
    private char correcta;
    private int puntosCorrecto;
    private int puntosIncorrecto;

    public Cuestionario(String pregunta, String a, String b, String c, String d,
                        char correcta, int puntosCorrecto, int puntosIncorrecto) {
        this.pregunta = pregunta;
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.correcta = correcta;
        this.puntosCorrecto = puntosCorrecto;
        this.puntosIncorrecto = puntosIncorrecto;
    }

    public String getPregunta() { return pregunta; }
    public String getA() { return a; }
    public String getB() { return b; }
    public String getC() { return c; }
    public String getD() { return d; }
    public char getCorrecta() { return correcta; }

    public int getPuntosCorrecto() { return puntosCorrecto; }
    public int getPuntosIncorrecto() { return puntosIncorrecto; }

    public String getTextoOpcion(char op) {
        switch (op) {
            case 'A': return a;
            case 'B': return b;
            case 'C': return c;
            case 'D': return d;
            default: return "";
        }
    }
}