package patronesCreacionales.builder.ejer2;

public class FichaTecnica {

    // Atributos
    private final String contenido;

    // Constructor
    public FichaTecnica(String contenido) {
        this.contenido = contenido;
    }

    // Getter
    public String getContenido() {
        return contenido;
    }

    @Override
    public String toString() {
        return contenido;
    }
}