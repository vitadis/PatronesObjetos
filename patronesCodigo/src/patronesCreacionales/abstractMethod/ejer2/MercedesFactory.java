package patronesCreacionales.abstractMethod.ejer2;

public class MercedesFactory implements VehiculoFactory {
    @Override
    public Coche crearCoche() {
        return new CocheMercedes();
    }

    @Override
    public Furgoneta crearFurgoneta() {
        return new FurgonetaMercedes();
    }
}