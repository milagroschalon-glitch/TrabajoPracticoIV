package gaming;
public class Gamer {

    private final String alias;
    private final String nombre;
    private int mapas;
    private int ganados;
    private boolean libre = true;

    public Gamer(String alias, String nombre) {
        this.alias = alias;
        this.nombre = nombre;
    }

    public void anotarMapa(boolean ganado) {
        mapas++;
        if (ganado) {
            ganados++;
        }
    }

    public double porcentajeVictorias() {
        return mapas == 0 ? 0.0 : (ganados * 100.0) / mapas;
    }

    void marcarLibre(boolean libre) {
        this.libre = libre;
    }

    public boolean libre() {
        return libre;
    }

    public String alias() {
        return alias;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %d mapas / %d ganados / %.1f%%%s",
                alias, nombre, mapas, ganados, porcentajeVictorias(),
                libre ? " [LIBRE]" : "");
    }
}
