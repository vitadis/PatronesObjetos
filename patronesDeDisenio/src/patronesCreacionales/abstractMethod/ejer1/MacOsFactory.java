package patronesCreacionales.abstractMethod.ejer1;

public class MacOsFactory implements GUIFactory {

    @Override
    public Boton crearBoton() {
        return new BotonMacOs();
    }

    @Override
    public Ventana crearVentana() {
        return new VentanaMacOs();
    }
}