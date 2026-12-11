package patronesCreacionales.builder.ejer3;

public class MarkDown {
    private String titulo;
    private String continido;
    private String encabezado;
    private String piePagina;

    public MarkDown(MarkDownReporteBuilder builder) {
        if(builder == null)return;
        this.titulo = builder.getTitulo();
        this.continido = builder.getContinido();
        this.encabezado = builder.getEncabezado();
        this.piePagina = builder.getPiePagina();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getContinido() {
        return continido;
    }

    public String getEncabezado() {
        return encabezado;
    }

    public String getPiePagina() {
        return piePagina;
    }

    @Override
    public String toString() {
        return "MarkDown{" +
                "titulo='" + titulo + '\'' +
                ", continido='" + continido + '\'' +
                ", encabezado='" + encabezado + '\'' +
                ", piePagina='" + piePagina + '\'' +
                '}';
    }
}
