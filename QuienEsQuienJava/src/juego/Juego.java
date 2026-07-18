package juego;

public class Juego {
    private final Personaje[] listaPersonajes;

    public Juego() {
        this.listaPersonajes = new Personaje[12];

        // Parámetros: nombre, esMujer, usaLentes, tieneOjosCerrados, seLeVenLosDientes

        // --- FILA 1 ---
        this.listaPersonajes[0] = new Personaje("pedro", false, false, false, true);
        this.listaPersonajes[1] = new Personaje("maría", true, false, false, true);
        this.listaPersonajes[2] = new Personaje("ana", true, false, false, true);
        this.listaPersonajes[3] = new Personaje("juan", false, true, false, false); // Antifaz cuenta como lentes

        // --- FILA 2 ---
        this.listaPersonajes[4] = new Personaje("mario", false, true, true, false);
        this.listaPersonajes[5] = new Personaje("andrea", true, false, false, true);
        this.listaPersonajes[6] = new Personaje("fernando", false, false, true, true);
        this.listaPersonajes[7] = new Personaje("patricia", true, true, false, true);

        // --- FILA 3 ---
        this.listaPersonajes[8] = new Personaje("hugo", false, true, false, true); // Antifaz cuenta como lentes
        this.listaPersonajes[9] = new Personaje("iván", false, false, true, true);
        this.listaPersonajes[10] = new Personaje("carmen", true, true, false, true);
        this.listaPersonajes[11] = new Personaje("rubén", false, false, true, false);
    }

    public Personaje elegirPersonajeSecreto() {
        int indiceAleatorio = (int) (Math.random() * this.listaPersonajes.length);
        return this.listaPersonajes[indiceAleatorio];
    }

    public String obtenerRespuesta(Personaje p, int opcionPregunta) {
        switch (opcionPregunta) {
            case 0: return p.isEsMujer() ? "si" : "no";
            case 1: return p.isUsaLentes() ? "si" : "no";
            case 2: return p.isTieneOjosCerrados() ? "si" : "no";
            case 3: return p.isSeLeVenLosDientes() ? "si" : "no";
            default: return "no";
        }
    }
}