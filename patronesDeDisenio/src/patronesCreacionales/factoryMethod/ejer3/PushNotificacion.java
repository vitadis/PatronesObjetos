package patronesCreacionales.factoryMethod.ejer3;

public class PushNotificacion implements Notificacion {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[PUSH] Dispositivo: " + destinatario + " | Alerta: " + mensaje);
    }
}