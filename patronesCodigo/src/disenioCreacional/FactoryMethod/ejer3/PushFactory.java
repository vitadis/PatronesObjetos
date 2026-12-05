package disenioCreacional.FactoryMethod.ejer3;

public class PushFactory extends NotificacionFactory {
    @Override
    public Notificacion crearNotificacion() {
        return new PushNotificacion();
    }
}