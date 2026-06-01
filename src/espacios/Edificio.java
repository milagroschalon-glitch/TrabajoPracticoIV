package espacios;

import java.util.ArrayList;
import java.util.List;
public class Edificio {

    private final String denominacion;
    private final String ciudad;
    private final List<Oficina> oficinas = new ArrayList<>();

    public Edificio(String denominacion, String ciudad) {
        this.denominacion = denominacion;
        this.ciudad = ciudad;
    }

    public Oficina habilitarOficina(String etiqueta) {
        Oficina oficina = new Oficina(etiqueta);
        oficinas.add(oficina);
        return oficina;
    }

    public List<Oficina> disponibles() {
        return oficinas.stream().filter(Oficina::libre).toList();
    }

    public void clausurar() {
        oficinas.clear();
    }

    public List<Oficina> oficinas() {
        return List.copyOf(oficinas);
    }

    public String denominacion() {
        return denominacion;
    }

    public String ciudad() {
        return ciudad;
    }
}
