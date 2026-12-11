package patronesCreacionales.prototype.ejer1;

public class Texto implements ElementoGrafico {
    private Estilo estilo;
    private int id;

    public Texto(int id, Estilo estilo) {
        this.id = id;
        this.estilo = estilo;
    }

    public Estilo getEstilo() {
        return estilo;
    }

    public void setEstilo(Estilo estilo) {
        this.estilo = estilo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public ElementoGrafico clonar() {
        return new Texto(this.id, this.estilo);
    }

    @Override
    public String toString() {
        return "Texto{" +
                "estilo=" + estilo +
                ", id=" + id +
                '}';
    }
}
