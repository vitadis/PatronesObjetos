package patronesCreacionales.factoryMethod.ejer2;

public class Marketing extends Departamento{

    public Marketing() {
        crearDocumentacion();
    }

    @Override
    public void crearDocumentacion() {
        documentacion = new Canva();
    }
}
