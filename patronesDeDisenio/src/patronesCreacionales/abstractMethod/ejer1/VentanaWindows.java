package patronesCreacionales.abstractMethod.ejer1;

public class VentanaWindows implements Ventana {

    @Override
    public void crear() {
        System.out.println("Se creo una ventana Windows");
    }
}