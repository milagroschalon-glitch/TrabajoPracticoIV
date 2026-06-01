package universidad;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Profesor {

    private final String legajo;
    private final String nombre;
    private final int topeHoras;
    private final List<Asignatura> asignaturas = new ArrayList<>();

    public Profesor(String legajo, String nombre, int topeHoras) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.topeHoras = topeHoras;
    }

    void tomarAsignatura(Asignatura asignatura) {
        if (!asignaturas.contains(asignatura)) {
            asignaturas.add(asignatura);
        }
    }

    public int horasAsignadas() {
        return asignaturas.stream().mapToInt(Asignatura::horasSemanales).sum();
    }

    public boolean dentroDelTope() {
        return horasAsignadas() <= topeHoras;
    }

    public List<Asignatura> asignaturas() {
        return Collections.unmodifiableList(asignaturas);
    }

    public String nombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return String.format("%s (legajo %s) %d/%dh -> %s",
                nombre, legajo, horasAsignadas(), topeHoras,
                dentroDelTope() ? "OK" : "EXCEDE TOPE");
    }
}
