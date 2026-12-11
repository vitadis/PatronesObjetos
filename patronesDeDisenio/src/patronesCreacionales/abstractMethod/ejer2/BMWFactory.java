package patronesCreacionales.abstractMethod.ejer2;

public class BMWFactory implements VehiculoFactory {
    @Override
    public Coche crearCoche() {
        return new CocheBMW();
    }

    @Override
    public Motocicleta crearMotocicleta() {
        return new MotocicletaBMW();
    }
}