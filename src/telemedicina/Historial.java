package telemedicina;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Historial {

    private final String folio;
    private final List<RegistroClinico> registros = new ArrayList<>();

    Historial(String folio) {
        this.folio = folio;
    }

    public void anotar(LocalDate fecha, RegistroClinico.Categoria categoria,
                       String descripcion, String profesional) {
        registros.add(new RegistroClinico(fecha, categoria, descripcion, profesional));
    }

    public String evolucionHistorica() {
        StringBuilder sb = new StringBuilder("Evolucion del folio ").append(folio).append(":\n");
        registros.stream()
                .sorted((a, b) -> a.fecha().compareTo(b.fecha()))
                .forEach(r -> sb.append("   ").append(r).append('\n'));
        if (registros.isEmpty()) {
            sb.append("   (sin registros)\n");
        }
        return sb.toString();
    }

    public int totalRegistros() {
        return registros.size();
    }
}
