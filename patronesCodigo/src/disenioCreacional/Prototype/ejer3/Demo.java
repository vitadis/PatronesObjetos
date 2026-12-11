package disenioCreacional.Prototype.ejer3;

import java.util.Map;

public class Demo {
    public static void prueba_ejercicio3_prototype() {
        CatalogoInfraestructura ci = new CatalogoInfraestructura();
        // plantilla principal
        ci.registrarPlantilla("api-produccion",
                new ConfiguracionServidor(
                        new RedConfig(8080, "127.0.0.1"),
                        Map.of("ENV", "PROD", "LOG_LEVEL", "INFO")));

        // entorno de pagos
        ConfiguracionServidor pagos = ci.crearDesdePlantilla("api-produccion");
        pagos.getRedConfig().setHost("10.0.1.10");
        pagos.getRedConfig().setPuerto(8081);
        pagos.getVariablesEntorno().put("SERVICIO", "PAGOS");

        // entorno de usuariso
        ConfiguracionServidor usuarios = ci.crearDesdePlantilla("api-produccion");
        usuarios.getRedConfig().setHost("10.0.1.20");
        usuarios.getRedConfig().setPuerto(8082);
        usuarios.getVariablesEntorno().put("SERVICIO", "USUARIOS");

        // otra plantilla
        ci.registrarPlantilla("api-pagos-base", pagos);

        System.out.println("----- MIS ENTORNOS -----");
        System.out.println("Pagos: " + pagos);
        System.out.println("Usuarios: " + usuarios);

        System.out.println("\n----- TODOS MIS COMPONENTES DE MI PLANTILLA -----");
        ci.getCatalogo().forEach(ci::println);
    }
}