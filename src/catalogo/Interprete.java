package catalogo;
public record Interprete(String nombre) {

    @Override
    public String toString() {
        return nombre;
    }
}
