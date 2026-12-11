package patronesCreacionales.builder.ejer3;

public class MarkDownReporteBuilder implements ReporteBuilder {
    private String titulo;
    private String continido;
    private String encabezado;
    private String piePagina;

    // getters
    public String getEncabezado() {
        return encabezado;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getContinido() {
        return continido;
    }

    public String getPiePagina() {
        return piePagina;
    }

    @Override
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void setContenido(String contenido) {
        this.continido = continido;
    }

    @Override
    public void setEncabezado(String encabezado) {
        this.encabezado = encabezado;
    }

    @Override
    public void setPiePagina(String piePagina) {
        this.piePagina = piePagina;
    }

    @Override
    public void reset() {
        this.titulo = null;
        this.continido = null;
        this.piePagina = null;
        this.encabezado = null;
    }

    public MarkDown getResult() {
        return new MarkDown(this);
    }
}
