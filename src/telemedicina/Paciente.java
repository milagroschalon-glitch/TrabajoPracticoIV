package telemedicina;
public class Paciente {

    private final String documento;
    private final String nombre;
    private Historial historial;
    private boolean enSistema = true;

    public Paciente(String documento, String nombre) {
        this.documento = documento;
        this.nombre = nombre;
        this.historial = new Historial("F-" + documento);
    }

    public Historial historial() {
        if (!enSistema) {
            throw new IllegalStateException("El paciente fue dado de baja: su historial fue eliminado.");
        }
        return historial;
    }

    public void retirarDelSistema() {
        this.historial = null;
        this.enSistema = false;
    }

    public boolean enSistema() {
        return enSistema;
    }

    public String nombre() {
        return nombre;
    }
}
