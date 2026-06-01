package ferrocarril;
public class AppFerrocarril {

    public static void main(String[] args) {
        System.out.println("########## EJERCICIO 3: LOGISTICA DE AZUCAR ##########\n");

        Tren expreso = new Tren("EXPRESO-ZAFRA",
                new Maquina("SER-2201", 4500), "Ingenio Santa Rosa", "Terminal Portuaria");

        Vagon a = new Vagon("VC-100", 48);
        Vagon b = new Vagon("VC-101", 52);
        Vagon c = new Vagon("VC-102", 60);
        expreso.enganchar(a);
        expreso.enganchar(b);
        expreso.enganchar(c);

        System.out.println(expreso.maquina());
        System.out.println(expreso.itinerario());
        System.out.println("Formacion: " + expreso.formacion());
        System.out.printf("Carga total: %.1f t%n%n", expreso.cargaTotalToneladas());

        System.out.println(">> Se desengancha VC-102 y se reasigna a un tren de apoyo");
        Vagon reasignado = expreso.desenganchar(c);
        Tren apoyo = new Tren("APOYO-NORTE",
                new Maquina("SER-2330", 3800), "Ingenio La Florida", "Terminal Portuaria");
        apoyo.enganchar(reasignado);

        System.out.printf("Carga EXPRESO-ZAFRA: %.1f t%n", expreso.cargaTotalToneladas());
        System.out.printf("Carga APOYO-NORTE  : %.1f t%n%n", apoyo.cargaTotalToneladas());

        System.out.println(">> Se cancela el viaje del expreso");
        expreso.cancelar();
        System.out.println(expreso.itinerario());
        System.out.println("El vagon reasignado sigue util en el otro tren: " + apoyo.formacion());
    }
}
