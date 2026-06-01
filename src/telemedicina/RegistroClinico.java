package telemedicina;

import java.time.LocalDate;
record RegistroClinico(LocalDate fecha, Categoria categoria, String descripcion, String profesional) {

    enum Categoria { DIAGNOSTICO, RECETA, ESTUDIO }

    @Override
    public String toString() {
        return String.format("%s | %-11s | %s | Dr/a. %s",
                fecha, categoria, descripcion, profesional);
    }
}
