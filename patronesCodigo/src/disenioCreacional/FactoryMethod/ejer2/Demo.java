package disenioCreacional.FactoryMethod.ejer2;

public class Demo {

    /**
     * <h1>Justificación y respuesta a las preguntas del enunciado:</h1>
     *
     * 1.- El método crearDocumentacion() devuelve void porque su finalidad es generar
     * y conservar el informe para poder utilizarlo cuando sea necesario.
     *<br/>
     * 2.- Utilizo una interfaz como contrato para obligar a cada departamento a
     * implementar su propio método de creación de informes, permitiendo cambiar
     * el tipo de documentación sin modificar la estructura general.
     *<br/>
     * 3.- Para añadir un nuevo departamento basta con extender la superclase e
     * implementar el método crearInforme() definido en el contrato.
     */
    public static void prueba_ejercicio2_factory_method(){
        // pruebas por departamento
        Departamento departamento1 = new Marketing();

        Contabilidad departamento2 = new Contabilidad(Contabilidad.GestionContabilidad.BALANCES);

        RecursosHumanos departamento3 = new RecursosHumanos(RecursosHumanos.GestionReHumanos.CONTRATOS);

        departamento1.getDocumentacion().crear();
        departamento2.getDocumentacion().crear();
        departamento3.getDocumentacion().crear();

        // cambiando la documentación
        departamento2.setTipoGestion(Contabilidad.GestionContabilidad.FACTURAS);
        departamento2.crearDocumentacion();
        departamento2.getDocumentacion().crear();

        departamento3.setTipoGestion(RecursosHumanos.GestionReHumanos.EMPLEADOS);
        departamento3.crearDocumentacion();
        departamento3.getDocumentacion().crear();
    }
}
