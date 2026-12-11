package patronesCreacionales.factoryMethod.ejer3;

public class WhatsAppNotificacion implements Notificacion {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[WHATSAPP] Número: " + destinatario + " | Chat: " + mensaje);
    }
}