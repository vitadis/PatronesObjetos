package disenioCreacional.AbstractMethod.ejer3;

public class PostgreSQLFactory implements DatabaseFactory {
    @Override
    public Conexion crearConexion() {
        return new ConexionPostgreSQL();
    }

    @Override
    public Comando crearComando() {
        return new ComandoPostgreSQL();
    }
}