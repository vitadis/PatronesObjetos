package patronesCreacionales.factoryMethod.ejer2;

public class Excel implements Documentacion{

    @Override
    public void crear() {
        System.out.println("Creando un informe Excel");
    }
}
