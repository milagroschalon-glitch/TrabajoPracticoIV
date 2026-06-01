package universidad;
public class Carrera {

    private final String nombre;
    private final PlanEstudios plan;

    Carrera(String nombre, String vigenciaPlan) {
        this.nombre = nombre;
        this.plan = new PlanEstudios(vigenciaPlan);
    }

    public PlanEstudios plan() {
        return plan;
    }

    public boolean estructuraValida(int minimoAsignaturas) {
        return plan.asignaturas().size() >= minimoAsignaturas;
    }

    public String nombre() {
        return nombre;
    }
}
