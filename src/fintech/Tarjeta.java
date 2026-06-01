package fintech;
public record Tarjeta(String panEnmascarado, double tope) {

    public Tarjeta {
        if (tope < 0) {
            throw new IllegalArgumentException("El tope no puede ser negativo.");
        }
    }

    @Override
    public String toString() {
        return String.format("Tarjeta %s (tope $%,.0f)", panEnmascarado, tope);
    }
}
