package disenioCreacional.FactoryMethod.ejer3;

public class WhatsAppFactory extends NotificacionFactory {
    @Override
    public Notificacion crearNotificacion() {
        return new WhatsAppNotificacion();
    }
}