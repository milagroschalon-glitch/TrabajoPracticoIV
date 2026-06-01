package espacios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Deposito {

    private final List<Mobiliario> stock = new ArrayList<>();

    public void ingresar(Mobiliario pieza) {
        stock.add(pieza);
    }

    public Mobiliario egresar(Mobiliario pieza) {
        if (!stock.remove(pieza)) {
            throw new IllegalArgumentException("La pieza no se encuentra en deposito.");
        }
        return pieza;
    }

    public List<Mobiliario> stock() {
        return Collections.unmodifiableList(stock);
    }
}
