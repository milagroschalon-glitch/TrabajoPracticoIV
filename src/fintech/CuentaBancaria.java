package fintech;
public class CuentaBancaria {

    private final String identificador;
    private final Divisa divisa;
    private double fondos;

    CuentaBancaria(String identificador, Divisa divisa, double fondosIniciales) {
        if (fondosIniciales < 0) {
            throw new IllegalArgumentException("Los fondos iniciales no pueden ser negativos.");
        }
        this.identificador = identificador;
        this.divisa = divisa;
        this.fondos = fondosIniciales;
    }

    public void acreditar(double importe) {
        validarImporte(importe);
        fondos += importe;
    }

    public void debitar(double importe) {
        validarImporte(importe);
        if (importe > fondos) {
            throw new IllegalStateException("Fondos insuficientes en " + identificador + ".");
        }
        fondos -= importe;
    }

    private static void validarImporte(double importe) {
        if (importe <= 0) {
            throw new IllegalArgumentException("El importe debe ser mayor a cero.");
        }
    }

    public double equivalenteEnPesos() {
        return fondos * divisa.valorEnPesos();
    }

    public Divisa divisa() {
        return divisa;
    }

    public double fondos() {
        return fondos;
    }

    public String identificador() {
        return identificador;
    }

    @Override
    public String toString() {
        return String.format("%-12s | %-7s %,12.2f | equiv. $%,.2f",
                identificador, divisa.etiqueta(), fondos, equivalenteEnPesos());
    }
}
