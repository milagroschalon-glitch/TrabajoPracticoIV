package catalogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Capitulo {

    private final String titulo;
    private final int minutos;
    private final List<Interprete> elenco = new ArrayList<>();

    Capitulo(String titulo, int minutos) {
        if (minutos <= 0) {
            throw new IllegalArgumentException("La duracion debe ser positiva.");
        }
        this.titulo = titulo;
        this.minutos = minutos;
    }

    public void sumarInterprete(Interprete interprete) {
        if (!elenco.contains(interprete)) {
            elenco.add(interprete);
        }
    }

    public int minutos() {
        return minutos;
    }

    public String titulo() {
        return titulo;
    }

    public List<Interprete> elenco() {
        return Collections.unmodifiableList(elenco);
    }

    @Override
    public String toString() {
        return "'" + titulo + "' (" + minutos + "')";
    }
}
