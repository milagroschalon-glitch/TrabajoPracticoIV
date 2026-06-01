package universidad;
public class AppUniversidad {

    public static void main(String[] args) {
        System.out.println("########## EJERCICIO 7: PLANIFICACION ACADEMICA ##########\n");

        Facultad exactas = new Facultad("Facultad de Ciencias Exactas");
        Carrera sistemas = exactas.abrirCarrera("Licenciatura en Sistemas", "2026");
        Carrera matematica = exactas.abrirCarrera("Profesorado en Matematica", "2026");

        Asignatura algoritmos = sistemas.plan().sumarAsignatura("Algoritmos", 6);
        Asignatura redes = sistemas.plan().sumarAsignatura("Redes", 4);
        Asignatura calculo = matematica.plan().sumarAsignatura("Calculo Avanzado", 9);

        Profesor docenteA = new Profesor("L-901", "Lic. Andrea Paz", 12);
        algoritmos.designar(docenteA);
        redes.designar(docenteA);

        Profesor docenteB = new Profesor("L-902", "Lic. Sergio Maidana", 8);
        calculo.designar(docenteB); // 9h > 8h -> excede

        System.out.println("Facultad: " + exactas.nombre());
        for (Carrera c : exactas.carreras()) {
            System.out.println("   " + c.nombre() + " | plan " + c.plan().vigencia()
                    + " | " + c.plan().cargaHorariaTotal() + "h");
            c.plan().asignaturas().forEach(a -> System.out.println("      - " + a));
            System.out.println("      estructura valida (>=1): " + c.estructuraValida(1));
        }

        System.out.println("\nControl de carga horaria docente:");
        System.out.println("   " + docenteA);
        System.out.println("   " + docenteB);

        System.out.println("\n>> La facultad cierra");
        exactas.cerrar();
        System.out.println("Operativa: " + exactas.operativa());
        System.out.println("Carreras vigentes: " + exactas.carreras().size());
        System.out.println("Los docentes siguen existiendo (entidades independientes).");
    }
}
