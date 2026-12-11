package patronesCreacionales.factoryMethod.ejer3;

public class SMSFactory extends NotificacionFactory {
    @Override
    public Notificacion crearNotificacion() {
        return new SMSNotificacion();
    }
}