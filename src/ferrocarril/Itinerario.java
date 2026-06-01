package ferrocarril;
public class Itinerario {

    private final String partida;
    private final String llegada;
    private boolean vigente = true;

    Itinerario(String partida, String llegada) {
        this.partida = partida;
        this.llegada = llegada;
    }

    void anular() {
        this.vigente = false;
    }

    public boolean vigente() {
        return vigente;
    }

    @Override
    public String toString() {
        return "Itinerario " + partida + " => " + llegada + (vigente ? " (vigente)" : " (anulado)");
    }
}
