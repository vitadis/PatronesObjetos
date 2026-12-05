package disenioCreacional.FactoryMethod.ejer3;

public class Demo {
    public static void prueba_ejercicio3_factory_method() {
        procesarEnvio(new EmailFactory(), "usuario@dominio.com", "Tu factura está lista.");
        procesarEnvio(new PushFactory(), "token_dispositivo_123", "Tienes un nuevo seguidor.");
        procesarEnvio(new SMSFactory(), "+34600112233", "Tu código de verificación es 4829.");
        procesarEnvio(new WhatsAppFactory(), "+34600112233", "Tu pedido ha salido a reparto.");
    }

    private static void procesarEnvio(NotificacionFactory factory, String destinatario, String mensaje) {
        factory.notificar(destinatario, mensaje);
    }

}
