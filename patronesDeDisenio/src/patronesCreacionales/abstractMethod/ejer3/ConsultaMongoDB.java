package patronesCreacionales.abstractMethod.ejer3;

public class ConsultaMongoDB implements Comando {
    @Override
    public void ejecutar(String consulta) {
        System.out.println("Ejecutando consulta BSON/JSON en MongoDB: " + consulta);
    }
}