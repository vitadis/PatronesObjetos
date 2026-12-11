package patronesCreacionales.abstractMethod.ejer2;

public interface VehiculoFactory {

    default Coche crearCoche() {
        throw new UnsupportedOperationException("Este fabricante no produce coches.");
    }

    default Motocicleta crearMotocicleta() {
        throw new UnsupportedOperationException("Este fabricante no produce motocicletas.");
    }

    default Furgoneta crearFurgoneta() {
        throw new UnsupportedOperationException("Este fabricante no produce furgonetas.");
    }
}