package telemedicina;

import java.time.LocalDate;
public class AppTelemedicina {

    public static void main(String[] args) {
        System.out.println("########## EJERCICIO 2: TELEMEDICINA ##########\n");

        Paciente paciente = new Paciente("29444666", "Hernan Quiroga");

        Profesional clinico = new Profesional("MP-310", "Valeria Ortiz", "Clinica Medica");
        Profesional traumatologo = new Profesional("MP-415", "Gaston Ibarra", "Traumatologia");

        Teleconsulta primera = new Teleconsulta(LocalDate.of(2026, 2, 5), paciente, clinico);
        primera.documentar(RegistroClinico.Categoria.DIAGNOSTICO, "Cuadro gripal");
        primera.documentar(RegistroClinico.Categoria.RECETA, "Paracetamol 500mg");

        Teleconsulta segunda = new Teleconsulta(LocalDate.of(2026, 1, 18), paciente, traumatologo);
        segunda.documentar(RegistroClinico.Categoria.ESTUDIO, "Radiografia de rodilla sin lesiones");

        System.out.print(paciente.historial().evolucionHistorica());
        System.out.println("Registros totales: " + paciente.historial().totalRegistros() + "\n");

        System.out.println(">> Baja del paciente por privacidad");
        paciente.retirarDelSistema();
        System.out.println("Paciente en sistema: " + paciente.enSistema());
        System.out.println("Profesionales siguen activos: " + clinico + " / " + traumatologo);
        try {
            paciente.historial();
        } catch (IllegalStateException e) {
            System.out.println("Historial: " + e.getMessage());
        }
    }
}
