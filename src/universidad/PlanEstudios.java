package universidad;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Plan de estudios de una carrera.
 *
 * COMPOSICION con Carrera y con Asignatura: las materias se crean dentro del
 * plan y mueren con la carrera.
 */
public class PlanEstudios {

    private final String vigencia;
    private final List<Asignatura> asignaturas = new ArrayList<>();

    PlanEstudios(String vigencia) {
        this.vigencia = vigencia;
    }

    public Asignatura sumarAsignatura(String nombre, int horasSemanales) {
        Asignatura asignatura = new Asignatura(nombre, horasSemanales);
        asignaturas.add(asignatura);
        return asignatura;
    }

    public int cargaHorariaTotal() {
        return asignaturas.stream().mapToInt(Asignatura::horasSemanales).sum();
    }

    public List<Asignatura> asignaturas() {
        return Collections.unmodifiableList(asignaturas);
    }

    public String vigencia() {
        return vigencia;
    }
}
