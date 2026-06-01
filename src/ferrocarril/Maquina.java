package ferrocarril;
public record Maquina(String numeroSerie, int caballosFuerza) {

    @Override
    public String toString() {
        return "Locomotora " + numeroSerie + " (" + caballosFuerza + " HP)";
    }
}
