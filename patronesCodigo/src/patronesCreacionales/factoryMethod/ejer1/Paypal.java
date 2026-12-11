package patronesCreacionales.factoryMethod.ejer1;

public class Paypal implements CanalPago{

    @Override
    public void realizarPago(int cantidad) {
        System.out.printf("Pago con paypal: %d\n",cantidad);
    }
}
