package patronesCreacionales.builder.ejer3;

public class Director {

    public ReporteBuilder construirReporteEjecutivo(ReporteBuilder reporte){
        if (reporte == null)
            throw new NullPointerException("El reporte no tiene que ser nulo.");

        reporte.reset();
        reporte.setTitulo("Informe Ejecutivo");
        reporte.setContenido("Contenido ejecutivo");
        reporte.setPiePagina("numeral");
        return reporte;
    }
    public ReporteBuilder construirReporteCompleto(ReporteBuilder reporte){
        if (reporte == null)
            throw new NullPointerException("El reporte no tiene que ser nulo.");
        reporte.reset();
        reporte.setTitulo("Reporte Completo");
        reporte.setContenido("Contenido completo");
        reporte.setEncabezado("Calvin Company");
        reporte.setPiePagina("numeral");
        return reporte;
    }
}
