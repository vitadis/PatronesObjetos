package patronesCreacionales.factoryMethod.ejer2;

public class RecursosHumanos extends Departamento {
    public enum GestionReHumanos {
        EMPLEADOS, CONTRATOS
    }

    private GestionReHumanos tipoGestion;

    public RecursosHumanos(GestionReHumanos tipoGestion) {
        this.tipoGestion = tipoGestion;
        crearDocumentacion();
    }

    @Override
    public void crearDocumentacion() {
        if (tipoGestion == null) return;

        if (tipoGestion == GestionReHumanos.EMPLEADOS)
            documentacion = new Excel();
        else
            documentacion = new PDF();
    }

    public GestionReHumanos getTipoGestion() {
        return tipoGestion;
    }

    public void setTipoGestion(GestionReHumanos tipoGestion) {
        this.tipoGestion = tipoGestion;
    }

}
