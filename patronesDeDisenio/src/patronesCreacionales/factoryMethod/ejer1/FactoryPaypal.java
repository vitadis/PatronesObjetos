package patronesCreacionales.factoryMethod.ejer1;

public class FactoryPaypal extends FactoryPago {

    @Override
    protected CanalPago crearCanalPago() {
        return new Paypal();
    }
}
