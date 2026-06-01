package ferrocarril;
 public record Vagon(String patente, double toneladas) {

    public Vagon {
        if (toneladas <= 0) {
            throw new IllegalArgumentException("La capacidad del vagon debe ser positiva.");
        }
    }

    @Override
    public String toString() {
        return "Vagon " + patente + " (" + toneladas + " t)";
    }
}
