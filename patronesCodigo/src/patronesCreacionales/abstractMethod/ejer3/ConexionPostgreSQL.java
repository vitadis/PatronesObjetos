package patronesCreacionales.abstractMethod.ejer3;

public class ConexionPostgreSQL implements Conexion {
    @Override
    public void conectar() {
        System.out.println("Conectando a la base de datos PostgreSQL...");
    }
}
