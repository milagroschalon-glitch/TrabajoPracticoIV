package telemedicina;
public record Profesional(String matricula, String nombre, String especialidad) {

    @Override
    public String toString() {
        return nombre + " [" + especialidad + "]";
    }
}
