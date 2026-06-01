package telemedicina;

import java.time.LocalDate;
public class Teleconsulta {

    private final LocalDate fecha;
    private final Paciente paciente;
    private final Profesional profesional;

    public Teleconsulta(LocalDate fecha, Paciente paciente, Profesional profesional) {
        this.fecha = fecha;
        this.paciente = paciente;
        this.profesional = profesional;
    }

    public void documentar(RegistroClinico.Categoria categoria, String descripcion) {
        paciente.historial().anotar(fecha, categoria, descripcion, profesional.nombre());
    }
}
