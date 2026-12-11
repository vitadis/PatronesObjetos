package patronesCreacionales.factoryMethod.ejer2;

public class Canva implements Documentacion{

    @Override
    public void crear() {
        System.out.println("Creando un informe Canva");
    }
}
