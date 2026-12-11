package patronesCreacionales.abstractMethod.ejer3;

public class MySQLFactory implements DatabaseFactory {
    @Override
    public Conexion crearConexion() {
        return new ConexionMySQL();
    }

    @Override
    public Comando crearComando() {
        return new ComandoMySQL();
    }
}