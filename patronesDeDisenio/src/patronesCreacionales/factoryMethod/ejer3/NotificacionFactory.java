package patronesCreacionales.factoryMethod.ejer3;

public abstract class NotificacionFactory {

    // Factory Method: cada subclase decide qué instancia crear
    public abstract Notificacion crearNotificacion();

    // Lógica de negocio común que opera sobre la interfaz
    public void notificar(String destinatario, String mensaje) {
        Notificacion notificacion = crearNotificacion();
        notificacion.enviar(destinatario, mensaje);
    }
}