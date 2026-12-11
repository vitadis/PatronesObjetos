package patronesCreacionales.factoryMethod.ejer1;

public class FactoryMercadoPago extends FactoryPago {
    @Override
    protected CanalPago crearCanalPago() {
        return new MercadoPago();
    }
}
