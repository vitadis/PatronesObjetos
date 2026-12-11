package patronesCreacionales.factoryMethod.ejer2;

public abstract class Departamento {
    protected Documentacion documentacion;

    public abstract void crearDocumentacion();

    public Documentacion getDocumentacion() {
        return documentacion;
    }

}
