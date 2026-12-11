package patronesCreacionales.abstractMethod.ejer3;

public class ComandoPostgreSQL implements Comando {
    @Override
    public void ejecutar(String consulta) {
        System.out.println("Ejecutando sentencia SQL en PostgreSQL: " + consulta);
    }
}