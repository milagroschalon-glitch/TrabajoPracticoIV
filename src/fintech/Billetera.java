package fintech;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Billetera {

    private final String codigo;
    private final List<CuentaBancaria> cuentas = new ArrayList<>();
    private final List<Tarjeta> tarjetas = new ArrayList<>();
    private boolean activa = true;

    Billetera(String codigo) {
        this.codigo = codigo;
    }

    private void exigirActiva() {
        if (!activa) {
            throw new IllegalStateException("La billetera " + codigo + " ya no esta activa.");
        }
    }

    public CuentaBancaria crearCuenta(String identificador, Divisa divisa, double saldoInicial) {
        exigirActiva();
        CuentaBancaria cuenta = new CuentaBancaria(identificador, divisa, saldoInicial);
        cuentas.add(cuenta);
        return cuenta;
    }

    public void agregarTarjeta(Tarjeta tarjeta) {
        exigirActiva();
        if (!tarjetas.contains(tarjeta)) {
            tarjetas.add(tarjeta);
        }
    }

    public void trasladarTarjeta(Tarjeta tarjeta, Billetera destino) {
        exigirActiva();
        if (!tarjetas.remove(tarjeta)) {
            throw new IllegalArgumentException("La tarjeta no esta vinculada a esta billetera.");
        }
        destino.agregarTarjeta(tarjeta);
    }

    public void mover(CuentaBancaria origen, CuentaBancaria destino, double importe) {
        exigirActiva();
        if (!cuentas.contains(origen) || !cuentas.contains(destino)) {
            throw new IllegalArgumentException("Ambas cuentas deben ser de esta billetera.");
        }
        origen.debitar(importe);
        double pesos = importe * origen.divisa().valorEnPesos();
        destino.acreditar(pesos / destino.divisa().valorEnPesos());
    }

    public double saldoTotalPesos() {
        return cuentas.stream().mapToDouble(CuentaBancaria::equivalenteEnPesos).sum();
    }

    public void cerrar() {
        cuentas.clear();   // composicion: las cuentas dejan de existir
        tarjetas.clear();  // las tarjetas quedan libres (ya migradas o descartadas)
        activa = false;
    }

    public boolean activa() {
        return activa;
    }

    public List<CuentaBancaria> cuentas() {
        return Collections.unmodifiableList(cuentas);
    }

    public List<Tarjeta> tarjetas() {
        return Collections.unmodifiableList(tarjetas);
    }

    public String codigo() {
        return codigo;
    }
}
