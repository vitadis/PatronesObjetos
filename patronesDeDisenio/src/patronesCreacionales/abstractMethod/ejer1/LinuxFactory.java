package patronesCreacionales.abstractMethod.ejer1;

public class LinuxFactory implements GUIFactory {

    @Override
    public Boton crearBoton() {
        return new BotonLinux();
    }

    @Override
    public Ventana crearVentana() {
        return new VentanaLinux();
    }
}