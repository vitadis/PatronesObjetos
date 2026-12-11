package disenioCreacional.Prototype.ejer1;

public class Demo {
    public static void prueba_ejercicio1_prototype() {
        Estilo miEstilo = new Estilo("Arial","black","none");

        // objetos
        Tabla tabla = new Tabla(1,miEstilo);
        Imagen imagen = new Imagen(2,miEstilo);
        Texto texto = new Texto(3,miEstilo);

        // HACE REFERENCIA AL MISMO ESPACIO DE LA MEMORIA
        System.out.println("------ COPIA SUPERFICIAL ------");

        System.out.printf("Estilo inicial: %s\n%s\n%s",
                tabla,
                imagen,
                texto);

        miEstilo.setColor("red");

        System.out.printf("\nNuevo estilo: %s\n%s\n%s",
                tabla,
                imagen,
                texto);

        // DEEP COPY, CREA OTRO OBJETO INDEPENDIENTE
        System.out.println("\n------- COPIA PROFUNDA -------");
        Tabla nuevaTabla = (Tabla) tabla.clonar();
        tabla.setId(3);

        System.out.printf("\nObjeto principal:\n%s\nObjeto clonado:\n%s\n",tabla,nuevaTabla);

        // cambio nuevamente el estilo para ver si cambio
        miEstilo.setColor("brown");

        System.out.printf("\nObjeto principal:\n%s\nObjeto clonado:\n%s\n",tabla,nuevaTabla);




    }
}
