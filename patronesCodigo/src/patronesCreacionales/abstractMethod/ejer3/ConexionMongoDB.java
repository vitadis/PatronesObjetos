package patronesCreacionales.abstractMethod.ejer3;

public class ConexionMongoDB implements Conexion {
    @Override
    public void conectar() {
        System.out.println("Conectando al clúster de MongoDB...");
    }
}