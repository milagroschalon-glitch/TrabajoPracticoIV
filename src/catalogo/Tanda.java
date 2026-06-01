package catalogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Tanda {

    private final int orden;
    private final List<Capitulo> capitulos = new ArrayList<>();

    Tanda(int orden) {
        this.orden = orden;
    }

    public Capitulo sumarCapitulo(String titulo, int minutos) {
        Capitulo capitulo = new Capitulo(titulo, minutos);
        capitulos.add(capitulo);
        return capitulo;
    }

    public int minutosTanda() {
        return capitulos.stream().mapToInt(Capitulo::minutos).sum();
    }

    public int orden() {
        return orden;
    }

    public List<Capitulo> capitulos() {
        return Collections.unmodifiableList(capitulos);
    }
}
