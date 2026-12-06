package disenioCreacional.AbstractMethod.ejer2;

import java.util.Scanner;

public class Demo {

    public static void prueba_ejercicio2_abstract_method() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Factory (toyota, bmw, mercedes)");
            String respuesta = sc.nextLine();

            VehiculoFactory fabrica;

            switch (respuesta) {
                case "toyota" -> {
                    fabrica = new ToyotaFactory();
                    fabrica.crearCoche().conducir();
                    fabrica.crearMotocicleta().arrancar();
                }
                case "bmw" -> {
                    fabrica = new BMWFactory();
                    fabrica.crearCoche().conducir();
                    fabrica.crearMotocicleta().arrancar();
                }
                case "mercedes" -> {
                    fabrica = new MercedesFactory();
                    fabrica.crearCoche().conducir();
                    fabrica.crearFurgoneta().cargarMercancia();
                }
                default -> {
                    return;
                }
            }
        }
    }

}