package patronesCreacionales.abstractMethod.ejer3;

import java.util.Scanner;

public class Demo {

    public static void ejer3() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Factory (mysql, postgresql, mongodb)");
            String respuesta = sc.nextLine();

            DatabaseFactory fabrica;

            switch (respuesta) {
                case "mysql" -> {
                    fabrica = new MySQLFactory();
                }
                case "postgresql" -> {
                    fabrica = new PostgreSQLFactory();
                }
                case "mongodb" -> {
                    fabrica = new MongoDBFactory();
                }
                default -> {
                    return;
                }
            }

            fabrica.crearConexion().conectar();
            fabrica.crearComando().ejecutar("SELECT * FROM usuarios");
        }
    }
}