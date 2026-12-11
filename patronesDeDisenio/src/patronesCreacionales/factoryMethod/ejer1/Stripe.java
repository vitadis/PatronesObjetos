package patronesCreacionales.factoryMethod.ejer1;

public class Stripe implements CanalPago {
    @Override
    public void realizarPago(int cantidad) {
        System.out.printf("Pago con stripe: %d\n",cantidad);
    }
}
