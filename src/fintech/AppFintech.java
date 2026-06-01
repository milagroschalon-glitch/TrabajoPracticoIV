package fintech;
public class AppFintech {

    public static void main(String[] args) {
        System.out.println("########## EJERCICIO 1: NEOBANCO ##########\n");

        Titular pablo = new Titular("33555777", "Pablo Cardozo");
        Billetera billetera = pablo.billetera();

        CuentaBancaria pesos = billetera.crearCuenta("CTA-ARS", Divisa.ARS, 750_000);
        CuentaBancaria dolares = billetera.crearCuenta("CTA-USD", Divisa.USD, 1_200);
        CuentaBancaria cripto = billetera.crearCuenta("CTA-BTC", Divisa.BTC, 0.01);

        System.out.println("Titular: " + pablo.nombreCompleto());
        billetera.cuentas().forEach(c -> System.out.println("  " + c));
        System.out.printf("Patrimonio consolidado: $%,.2f%n%n", billetera.saldoTotalPesos());

        System.out.println(">> Movimiento de 250.000 ARS hacia la cuenta en USD");
        billetera.mover(pesos, dolares, 250_000);
        billetera.cuentas().forEach(c -> System.out.println("  " + c));
        System.out.printf("Patrimonio consolidado: $%,.2f%n%n", billetera.saldoTotalPesos());

        Tarjeta visa = new Tarjeta("**** 7788", 3_500_000);
        billetera.agregarTarjeta(visa);
        System.out.println("Tarjetas de Pablo: " + billetera.tarjetas());

        Titular romina = new Titular("31222444", "Romina Sosa");
        System.out.println(">> Pablo traslada su tarjeta a la billetera de Romina");
        billetera.trasladarTarjeta(visa, romina.billetera());
        System.out.println("Tarjetas de Pablo : " + billetera.tarjetas());
        System.out.println("Tarjetas de Romina: " + romina.billetera().tarjetas() + "\n");

        System.out.println(">> Baja del titular Pablo");
        pablo.baja();
        System.out.println("Billetera activa: " + billetera.activa());
        System.out.println("Cuentas que sobreviven: " + billetera.cuentas().size());
        System.out.println("La tarjeta sigue vigente en Romina: " + romina.billetera().tarjetas());
    }
}
