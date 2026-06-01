package ferrocarril;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Tren {

    private final String nombre;
    private final Maquina maquina;
    private final Itinerario itinerario;
    private final List<Vagon> formacion = new ArrayList<>();
    private boolean cancelado = false;

    public Tren(String nombre, Maquina maquina, String partida, String llegada) {
        this.nombre = nombre;
        this.maquina = maquina;
        this.itinerario = new Itinerario(partida, llegada);
    }

    public void enganchar(Vagon vagon) {
        if (cancelado) {
            throw new IllegalStateException("El viaje fue cancelado.");
        }
        if (!formacion.contains(vagon)) {
            formacion.add(vagon);
        }
    }

    public Vagon desenganchar(Vagon vagon) {
        if (!formacion.remove(vagon)) {
            throw new IllegalArgumentException("El vagon no integra esta formacion.");
        }
        return vagon;
    }

    public double cargaTotalToneladas() {
        return formacion.stream().mapToDouble(Vagon::toneladas).sum();
    }

    public void cancelar() {
        itinerario.anular();
        cancelado = true;
    }

    public Maquina maquina() {
        return maquina;
    }

    public Itinerario itinerario() {
        return itinerario;
    }

    public List<Vagon> formacion() {
        return Collections.unmodifiableList(formacion);
    }

    public String nombre() {
        return nombre;
    }
}
