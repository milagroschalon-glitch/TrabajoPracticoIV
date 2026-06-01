package universidad;

import java.util.ArrayList;
import java.util.List;
public class Facultad {

    private final String nombre;
    private final List<Carrera> carreras = new ArrayList<>();
    private boolean operativa = true;

    public Facultad(String nombre) {
        this.nombre = nombre;
    }

    public Carrera abrirCarrera(String nombre, String vigenciaPlan) {
        if (!operativa) {
            throw new IllegalStateException("La facultad esta cerrada.");
        }
        Carrera carrera = new Carrera(nombre, vigenciaPlan);
        carreras.add(carrera);
        return carrera;
    }

    public void cerrar() {
        carreras.clear();
        operativa = false;
    }

    public boolean operativa() {
        return operativa;
    }

    public List<Carrera> carreras() {
        return List.copyOf(carreras);
    }

    public String nombre() {
        return nombre;
    }
}
