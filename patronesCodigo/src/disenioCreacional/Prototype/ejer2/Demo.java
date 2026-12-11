package disenioCreacional.Prototype.ejer2;

import java.util.List;

public class Demo {
    public static void prueba_ejercicio2_prototype() {
        RegistroEnemigos registro = new RegistroEnemigos();

        // Son mis prototipos de personajes en el Map
        registro.registrarPrototipo("ORCO_BASICO",
                new Enemigo(
                        "Bigga",
                        100,
                        15,
                        new Posicion(0, 0),
                        List.of("Golpe con garrote")));

        registro.registrarPrototipo("ORCO_BERSERKER",
                new Enemigo(
                        "Bagga",
                        180,
                        35,
                        new Posicion(0, 0),
                        List.of("Hachazo doble", "Furia")));

        registro.registrarPrototipo("ARQUERO_ELFICO",
                new Enemigo(
                        "Flechin",
                        80,
                        25,
                        new Posicion(0, 0),
                        List.of("Disparo preciso", "Flecha venenosa")));

        registro.registrarPrototipo("DRAGON_JEFE",
                new Enemigo(
                        "Dragonino",
                        1000,
                        90,
                        new Posicion(0, 0),
                        List.of("Aliento de fuego", "Vuelo", "Coletazo")));

        // Generación de la oleada de 5 enemigos
        String[] claves = {
                "ORCO_BASICO",
                "ORCO_BASICO",
                "ORCO_BERSERKER",
                "ARQUERO_ELFICO",
                "DRAGON_JEFE"
        };

        for (int i = 0; i < claves.length; i++) {
            Enemigo unidad = registro.obtenerClon(claves[i]);
            unidad.setNombre(unidad.getNombre() + " #" + (i + 1));
            unidad.getPosicion().mover(20 * (i + 1), 10 * (i + 1));

            if (i == 0) {
                unidad.getHabilidades().add("Grito de guerra");
            }

            System.out.println(unidad);
        }

        System.out.println("\nPROTOTIPOS INTACTOS");
        registro.imprimirCatalogo();

        // Que pasa si no existe el prototipo?

        try{
            registro.obtenerClon("ANATOP");
        }catch(IllegalArgumentException e){
            System.out.println("EXCEPTION DE OBTENERCLON()\n\t -> "+e.getMessage());
        }

        // que pasa si llamo a un prototipo de mi registro, y le cambio los valores como por ejemplo la posicion?
        Enemigo enemigoOriginal = registro.obtenerClon("ORCO_BASICO");
        Enemigo enemigoCopia = registro.obtenerClon("ORCO_BASICO").clonar();
        enemigoCopia.setPosicion(new Posicion(10,10));

        System.out.println("\nREUSO DE OBJETOS (CLONAR)");
        System.out.println("Mi objeto guardado: "+enemigoOriginal);
        System.out.println("Mi objeto nuevo: "+enemigoCopia);
        System.out.println("Mi objeto guardado despues del cambio que hizo mi objeto nuevo: "+enemigoOriginal);

    }
}