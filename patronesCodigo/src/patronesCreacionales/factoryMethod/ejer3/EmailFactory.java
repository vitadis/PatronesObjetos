package patronesCreacionales.factoryMethod.ejer3;

public class EmailFactory extends NotificacionFactory {
    @Override
    public Notificacion crearNotificacion() {
        return new EmailNotificacion();
    }
}