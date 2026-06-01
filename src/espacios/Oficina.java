package espacios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Oficina {

    private final String etiqueta;
    private boolean libre = true;
    private final List<Mobiliario> inventario = new ArrayList<>();

    Oficina(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public void incorporar(Mobiliario pieza) {
        inventario.add(pieza);
    }

    public void remodelar(Deposito deposito) {
        inventario.forEach(deposito::ingresar);
        inventario.clear();
    }

    public void reservar() {
        this.libre = false;
    }

    public void liberar() {
        this.libre = true;
    }

    public boolean libre() {
        return libre;
    }

    public String etiqueta() {
        return etiqueta;
    }

    public List<Mobiliario> inventario() {
        return Collections.unmodifiableList(inventario);
    }

    @Override
    public String toString() {
        return "Oficina " + etiqueta + (libre ? " (libre)" : " (reservada)") + " " + inventario;
    }
}
