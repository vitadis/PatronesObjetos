package disenioCreacional.FactoryMethod.ejer1;

public class FactoryStripe extends FactoryPago{
    @Override
    protected CanalPago crearCanalPago() {
        return new Stripe();
    }
}
