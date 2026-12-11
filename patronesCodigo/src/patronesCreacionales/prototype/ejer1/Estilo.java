package patronesCreacionales.prototype.ejer1;

public class Estilo {
    private String fuente;
    private String color;
    private String margenes;

    public Estilo(String fuente, String color, String margenes) {
        this.fuente = fuente;
        this.color = color;
        this.margenes = margenes;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMargenes() {
        return margenes;
    }

    public void setMargenes(String margenes) {
        this.margenes = margenes;
    }

    // retornar este estilo
    public Estilo clonar(){
        return this;
    }

    @Override
    public String toString() {
        return "Estilo{" +
                "fuente='" + fuente + '\'' +
                ", color='" + color + '\'' +
                ", margenes='" + margenes + '\'' +
                '}';
    }
}
