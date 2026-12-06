package disenioCreacional.AbstractMethod.ejer3;

public interface DatabaseFactory {
    Conexion crearConexion();
    Comando crearComando();
}