package patronesCreacionales.abstractMethod.ejer3;

public interface DatabaseFactory {
    Conexion crearConexion();
    Comando crearComando();
}