package disenioCreacional.FactoryMethod.ejer1;

public class Checkout {
    public void pagar(FactoryPago fabrica, int cantidad){
        if (fabrica==null)return;
        CanalPago canalDePago = fabrica.crearCanalPago();
        canalDePago.realizarPago(cantidad);
    }

    // método para probar las fabricas
    public static void prueba_ejercicio1_factory_method(){
        new Checkout().pagar(new FactoryStripe(),100);
        new Checkout().pagar(new FactoryPaypal(),90);
        new Checkout().pagar(new FactoryMercadoPago(),80);
    }
}
