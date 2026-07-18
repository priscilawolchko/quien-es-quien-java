package juego;

public class Personaje {
    private final String nombre;
    private final boolean esMujer;
    private final boolean usaLentes;
    private final boolean tieneOjosCerrados;
    private final boolean seLeVenLosDientes;

    public Personaje(String nombre, boolean esMujer, boolean usaLentes, boolean tieneOjosCerrados, boolean seLeVenLosDientes) {
        this.nombre = nombre;
        this.esMujer = esMujer;
        this.usaLentes = usaLentes;
        this.tieneOjosCerrados = tieneOjosCerrados;
        this.seLeVenLosDientes = seLeVenLosDientes;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isEsMujer() {
        return esMujer;
    }

    public boolean isUsaLentes() {
        return usaLentes;
    }

    public boolean isTieneOjosCerrados() {
        return tieneOjosCerrados;
    }

    public boolean isSeLeVenLosDientes() {
        return seLeVenLosDientes;
    }
}