package patronesCreacionales.factoryMethod.ejer1;

public class MercadoPago implements CanalPago {

    @Override
    public void realizarPago(int cantidad) {
        System.out.printf("Pago con mercado pago: %d\n",cantidad);
    }
}
