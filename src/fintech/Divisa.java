package fintech;
public enum Divisa {

    ARS("Peso", 1.0),
    USD("Dolar", 1000.0),
    BTC("Bitcoin", 65_000_000.0);

    private final String etiqueta;
    private final double valorEnPesos;

    Divisa(String etiqueta, double valorEnPesos) {
        this.etiqueta = etiqueta;
        this.valorEnPesos = valorEnPesos;
    }

    public double valorEnPesos() {
        return valorEnPesos;
    }

    public String etiqueta() {
        return etiqueta;
    }
}
