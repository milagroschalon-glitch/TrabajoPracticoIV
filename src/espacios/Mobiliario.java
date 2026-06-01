package espacios;

/**
 * Pieza de mobiliario, modelada como record inmutable.
 *
 * AGREGACION con Oficina: al remodelar se retira y se guarda en el deposito,
 * por lo que sobrevive a los cambios de la oficina.
 */
public record Mobiliario(String sku, String nombre) {

    @Override
    public String toString() {
        return sku + ":" + nombre;
    }
}
