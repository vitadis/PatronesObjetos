package patronesCreacionales.prototype.ejer2;

import java.util.HashMap;
import java.util.Map;

public class RegistroEnemigos {
    private final Map<String, Enemigo> catalogo = new HashMap<>();

    public void registrarPrototipo(String clave, Enemigo enemigo) {
        if (clave == null || clave.isBlank() || enemigo == null) {
            return;
        }
        catalogo.put(clave.toUpperCase(), enemigo);
    }

    public Enemigo obtenerClon(String clave) {
        Enemigo prototipo = catalogo.get(clave.toUpperCase());
        if (prototipo == null) {
            throw new IllegalArgumentException("Prototipo no encontrado para la clave: " + clave);
        }
        // Devuelve una copia independiente, nunca la referencia original del caché
        return prototipo.clonar();
    }

    public void imprimirCatalogo() {
        catalogo.forEach((clave, enemigo) -> System.out.println("[" + clave + "] -> " + enemigo));
    }
}