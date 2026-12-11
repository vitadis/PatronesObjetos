package patronesCreacionales.factoryMethod.ejer2;

public class Word implements Documentacion{

    @Override
    public void crear() {
        System.out.println("Creando un informe Word");
    }
}
