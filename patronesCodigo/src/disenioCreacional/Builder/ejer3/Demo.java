package disenioCreacional.Builder.ejer3;

public class Demo {
    public static void prueba_ejercicio3_builder() {
        // comprobacion del director
        Director director = new Director();

        // objeto nulo
        try {
            director.construirReporteCompleto(null);
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }

        // coger las plantillas definidas
        HtmlReporteBuilder hrb = (HtmlReporteBuilder) director.construirReporteCompleto(new HtmlReporteBuilder());
        PdfReporteBuilder prb = (PdfReporteBuilder) director.construirReporteEjecutivo(new PdfReporteBuilder());

        // creacion de un objeto con getResult
        MarkDownReporteBuilder mdrb = new MarkDownReporteBuilder();
        mdrb.setTitulo("Reporte Ejemplo");
        mdrb.setContenido("Contenido Ejemplo");

        // visualizar los reportes
        System.out.printf("Reporte Completo: %s\nReporte Ejecutivo: %s\nReporte Creado Manualmente: %s",new Html(hrb),new Pdf(prb),mdrb.getResult());

        // Si quiero añadir otro reporte en este caso JSON, sin modificar el director solo agrego el nuevo model y creo su builder


    }
}
