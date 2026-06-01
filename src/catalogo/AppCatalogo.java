package catalogo;
public class AppCatalogo {

    public static void main(String[] args) {
        System.out.println("########## EJERCICIO 6: STREAMING ##########\n");

        Serie serie = new Serie("Frontera Sur");

        Tanda t1 = serie.sumarTanda(1);
        Capitulo c1 = t1.sumarCapitulo("Piloto", 50);
        Capitulo c2 = t1.sumarCapitulo("El pacto", 47);

        Tanda t2 = serie.sumarTanda(2);
        Capitulo c3 = t2.sumarCapitulo("Sin retorno", 53);

        Interprete int1 = new Interprete("Mariana Acosta");
        Interprete int2 = new Interprete("Tomas Herrera");
        c1.sumarInterprete(int1);
        c1.sumarInterprete(int2);
        c2.sumarInterprete(int1);
        c3.sumarInterprete(int2);

        System.out.println("Serie: " + serie.titulo());
        for (Tanda t : serie.tandas()) {
            System.out.println("   Temporada " + t.orden() + " (" + t.minutosTanda() + " min)");
            for (Capitulo c : t.capitulos()) {
                System.out.println("      " + c + " -> " + c.elenco());
            }
        }
        System.out.println("\nDuracion total: " + serie.duracionTotalMinutos()
                + " min (" + serie.duracionFormateada() + ")");
    }
}
