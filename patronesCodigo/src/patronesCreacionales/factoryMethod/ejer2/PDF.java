package patronesCreacionales.factoryMethod.ejer2;

public class PDF implements Documentacion{

    @Override
    public void crear() {
        System.out.println("Creando un informe PDF");
    }
}
