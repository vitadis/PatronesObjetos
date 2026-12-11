package patronesCreacionales.prototype.ejer3;

import java.util.HashMap;
import java.util.Map;

public class CatalogoInfraestructura {
    private Map<String, ConfiguracionServidor> catalogo;

    // se ejecuta al instanciar
    {
        catalogo = new HashMap<>();
    }

    public void registrarPlantilla(String nombrePlantilla, ConfiguracionServidor servidor) {
        if (nombrePlantilla == null || servidor == null) return;
        catalogo.put(nombrePlantilla, servidor.clone());
    }

    public ConfiguracionServidor crearDesdePlantilla(String nombrePlantilla) {
        ConfiguracionServidor prototipo = catalogo.get(nombrePlantilla);
        if (prototipo == null) {
            throw new IllegalArgumentException("No existe la plantilla: " + nombrePlantilla);
        }
        return prototipo.clone();
    }

    public Map<String, ConfiguracionServidor> getCatalogo() {
        return catalogo;
    }

    public void println(String clave, ConfiguracionServidor valor) {
        System.out.println(clave + ": " + valor);
    }
}