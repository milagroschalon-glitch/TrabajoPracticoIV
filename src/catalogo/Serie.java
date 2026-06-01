package catalogo;

import java.util.ArrayList;
import java.util.List;
public class Serie {

    private final String titulo;
    private final List<Tanda> tandas = new ArrayList<>();

    public Serie(String titulo) {
        this.titulo = titulo;
    }

    public Tanda sumarTanda(int orden) {
        Tanda tanda = new Tanda(orden);
        tandas.add(tanda);
        return tanda;
    }

    public int duracionTotalMinutos() {
        return tandas.stream().mapToInt(Tanda::minutosTanda).sum();
    }

    public String duracionFormateada() {
        int m = duracionTotalMinutos();
        return (m / 60) + "h " + (m % 60) + "m";
    }

    public String titulo() {
        return titulo;
    }

    public List<Tanda> tandas() {
        return List.copyOf(tandas);
    }
}
