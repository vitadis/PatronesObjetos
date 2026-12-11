package patronesCreacionales.abstractMethod.ejer1;

import java.util.Scanner;

public class Demo {

    public static void ejer1() {
        //
        try(Scanner sc = new Scanner(System.in)){
            // escoje bien
            System.out.println("Factory (linux, windows, macOs)");
            String respuesta = sc.nextLine();

            GUIFactory fabrica;

            switch (respuesta){
                case "linux" -> {
                    fabrica = new LinuxFactory();
                }
                case "windows" -> {
                    fabrica = new WindowsFactory();
                }
                case "macOs" -> {
                    fabrica = new MacOsFactory();
                }
                default -> {return;}
            }

            fabrica.crearBoton().crear();
            fabrica.crearVentana().crear();
        }
    }
}
