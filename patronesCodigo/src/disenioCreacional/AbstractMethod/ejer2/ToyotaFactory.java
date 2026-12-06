package disenioCreacional.AbstractMethod.ejer2;

public class ToyotaFactory implements VehiculoFactory {
    @Override
    public Coche crearCoche() {
        return new CocheToyota();
    }

    @Override
    public Motocicleta crearMotocicleta() {
        return new MotocicletaToyota();
    }
}