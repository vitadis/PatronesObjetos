package patronesCreacionales.builder.ejer3;

public interface ReporteBuilder {
    public void setTitulo(String titulo);

    public void setContenido(String contenido);

    public void setEncabezado(String encabezado);

    public void setPiePagina(String piePagina);

    public void reset();
}
