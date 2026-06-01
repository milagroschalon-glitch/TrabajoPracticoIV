package gaming;
record Galardon(String competencia, int temporada, double premioUsd) {

    @Override
    public String toString() {
        return String.format("%s T%d ($%,.0f)", competencia, temporada, premioUsd);
    }
}
