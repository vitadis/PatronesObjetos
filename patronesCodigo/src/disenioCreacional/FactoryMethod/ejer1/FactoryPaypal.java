package disenioCreacional.FactoryMethod.ejer1;

public class FactoryPaypal extends FactoryPago {

    @Override
    protected CanalPago crearCanalPago() {
        return new Paypal();
    }
}
