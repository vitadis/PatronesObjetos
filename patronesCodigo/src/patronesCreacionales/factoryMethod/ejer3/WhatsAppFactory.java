package patronesCreacionales.factoryMethod.ejer3;

public class WhatsAppFactory extends NotificacionFactory {
    @Override
    public Notificacion crearNotificacion() {
        return new WhatsAppNotificacion();
    }
}