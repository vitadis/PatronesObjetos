package patronesCreacionales.abstractMethod.ejer3;

public class MongoDBFactory implements DatabaseFactory {
    @Override
    public Conexion crearConexion() {
        return new ConexionMongoDB();
    }

    @Override
    public Comando crearComando() {
        return new ConsultaMongoDB();
    }
}
