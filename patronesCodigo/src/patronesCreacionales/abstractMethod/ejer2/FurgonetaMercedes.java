package patronesCreacionales.abstractMethod.ejer2;

public class FurgonetaMercedes implements Furgoneta {
    @Override
    public void cargarMercancia() {
        System.out.println("Cargando mercancía en una furgoneta Mercedes (ej. Sprinter).");
    }
}