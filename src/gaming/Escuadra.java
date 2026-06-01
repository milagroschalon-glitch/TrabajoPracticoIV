package gaming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Escuadra {

    private final String nombre;
    private final List<Gamer> roster = new ArrayList<>();
    private final Vitrina vitrina;
    private boolean disuelta = false;

    public Escuadra(String nombre) {
        this.nombre = nombre;
        this.vitrina = new Vitrina();
    }

    public void incorporar(Gamer gamer) {
        if (disuelta) {
            throw new IllegalStateException("La escuadra esta disuelta.");
        }
        if (!roster.contains(gamer)) {
            roster.add(gamer);
            gamer.marcarLibre(false);
        }
    }

    public Vitrina vitrina() {
        if (disuelta) {
            throw new IllegalStateException("La vitrina ya no existe: la escuadra se disolvio.");
        }
        return vitrina;
    }

    public void disolver() {
        roster.forEach(g -> g.marcarLibre(true));
        roster.clear();
        disuelta = true;
    }

    public boolean disuelta() {
        return disuelta;
    }

    public List<Gamer> roster() {
        return Collections.unmodifiableList(roster);
    }

    public String nombre() {
        return nombre;
    }
}
