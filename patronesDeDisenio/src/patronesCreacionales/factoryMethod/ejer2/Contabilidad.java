package patronesCreacionales.factoryMethod.ejer2;

public class Contabilidad extends Departamento {
    public enum GestionContabilidad {
        FACTURAS, BALANCES
    }

    private GestionContabilidad tipoGestion;

    public Contabilidad(GestionContabilidad tipoGestion) {
        this.tipoGestion = tipoGestion;
        crearDocumentacion();
    }

    @Override
    public void crearDocumentacion() {
        if (tipoGestion == null) return;

        if (tipoGestion == GestionContabilidad.FACTURAS)
            documentacion = new Excel();
        else
            documentacion = new Word();
    }

    public GestionContabilidad getTipoGestion() {
        return tipoGestion;
    }

    public void setTipoGestion(GestionContabilidad tipoGestion) {
        this.tipoGestion = tipoGestion;
    }

}
