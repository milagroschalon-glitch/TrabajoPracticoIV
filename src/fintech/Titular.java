package fintech;
public class Titular {

    private final String documento;
    private final String nombreCompleto;
    private final Billetera billetera;

    public Titular(String documento, String nombreCompleto) {
        this.documento = documento;
        this.nombreCompleto = nombreCompleto;
        this.billetera = new Billetera("WALLET-" + documento);
    }

    public void baja() {
        billetera.cerrar();
    }

    public Billetera billetera() {
        return billetera;
    }

    public String nombreCompleto() {
        return nombreCompleto;
    }

    public String documento() {
        return documento;
    }
}
