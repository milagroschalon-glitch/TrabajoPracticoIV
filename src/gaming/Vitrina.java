package gaming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Vitrina {

    private final List<Galardon> galardones = new ArrayList<>();

    Vitrina() {
    }

    public void sumarGalardon(String competencia, int temporada, double premioUsd) {
        galardones.add(new Galardon(competencia, temporada, premioUsd));
    }

    public double premiosAcumulados() {
        return galardones.stream().mapToDouble(Galardon::premioUsd).sum();
    }

    public List<Galardon> galardones() {
        return Collections.unmodifiableList(galardones);
    }
}
