package universidad;
public class Asignatura {

    private final String nombre;
    private final int horasSemanales;
    private Profesor profesor;

    Asignatura(String nombre, int horasSemanales) {
        if (horasSemanales <= 0) {
            throw new IllegalArgumentException("Las horas semanales deben ser positivas.");
        }
        this.nombre = nombre;
        this.horasSemanales = horasSemanales;
    }

    public void designar(Profesor profesor) {
        this.profesor = profesor;
        profesor.tomarAsignatura(this);
    }

    public int horasSemanales() {
        return horasSemanales;
    }

    public String nombre() {
        return nombre;
    }

    public Profesor profesor() {
        return profesor;
    }

    @Override
    public String toString() {
        return nombre + " (" + horasSemanales + "h, "
                + (profesor != null ? profesor.nombre() : "sin docente") + ")";
    }
}
