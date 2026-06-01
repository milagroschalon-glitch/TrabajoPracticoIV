package gaming;
public class AppGaming {

    public static void main(String[] args) {
        System.out.println("########## EJERCICIO 5: E-SPORTS ##########\n");

        Escuadra escuadra = new Escuadra("Andes Gaming");

        Gamer uno = new Gamer("Falcon", "Nicolas Brizuela");
        Gamer dos = new Gamer("Nova", "Camila Reyes");
        escuadra.incorporar(uno);
        escuadra.incorporar(dos);

        uno.anotarMapa(true);
        uno.anotarMapa(true);
        uno.anotarMapa(true);
        uno.anotarMapa(false);
        dos.anotarMapa(true);
        dos.anotarMapa(false);

        escuadra.vitrina().sumarGalardon("Major Buenos Aires", 2025, 75_000);
        escuadra.vitrina().sumarGalardon("Liga Andina", 2026, 40_000);

        System.out.println("Escuadra: " + escuadra.nombre());
        escuadra.roster().forEach(g -> System.out.println("   " + g));
        System.out.println("Vitrina: " + escuadra.vitrina().galardones());
        System.out.printf("Premios acumulados: $%,.0f%n%n", escuadra.vitrina().premiosAcumulados());

        System.out.println(">> La escuadra se disuelve");
        escuadra.disolver();
        System.out.println("Disuelta: " + escuadra.disuelta());
        System.out.println("Los gamers quedan libres:");
        System.out.println("   " + uno);
        System.out.println("   " + dos);
        try {
            escuadra.vitrina();
        } catch (IllegalStateException e) {
            System.out.println("Vitrina: " + e.getMessage());
        }
    }
}
