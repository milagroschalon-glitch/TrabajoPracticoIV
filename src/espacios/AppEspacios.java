package espacios;
public class AppEspacios {

    public static void main(String[] args) {
        System.out.println("########## EJERCICIO 4: COWORKING ##########\n");

        Edificio hub = new Edificio("Hub Central", "Cordoba");
        Oficina a = hub.habilitarOficina("A-1");
        Oficina b = hub.habilitarOficina("B-2");
        Oficina cc = hub.habilitarOficina("C-3");

        a.incorporar(new Mobiliario("ESC-10", "Escritorio doble"));
        a.incorporar(new Mobiliario("SIL-10", "Silla ergonomica"));
        b.incorporar(new Mobiliario("ESC-20", "Escritorio individual"));
        b.reservar();

        System.out.println("Edificio " + hub.denominacion() + " (" + hub.ciudad() + ")");
        System.out.println("Oficinas disponibles:");
        hub.disponibles().forEach(o -> System.out.println("   " + o));
        System.out.println();

        Deposito deposito = new Deposito();
        System.out.println(">> Remodelacion de la oficina A-1: su mobiliario va al deposito");
        a.remodelar(deposito);
        System.out.println("Inventario A-1 : " + a.inventario());
        System.out.println("Deposito       : " + deposito.stock());
        System.out.println();

        Mobiliario reutilizada = deposito.egresar(deposito.stock().get(0));
        cc.incorporar(reutilizada);
        System.out.println("Oficina C-3 reutiliza mobiliario: " + cc);
        System.out.println();

        System.out.println(">> Clausura del edificio");
        hub.clausurar();
        System.out.println("Oficinas que sobreviven: " + hub.oficinas().size());
        System.out.println("El deposito conserva el resto: " + deposito.stock());
    }
}
