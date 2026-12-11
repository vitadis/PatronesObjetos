package patronesCreacionales.prototype.ejer1;

public class Imagen implements ElementoGrafico {
    private Estilo estilo;
    private int id;

    public Imagen(int id,Estilo estilo) {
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
        return new Imagen(this.id,this.estilo);
    }

    @Override
    public String toString() {
        return "Imagen{" +
                "estilo=" + estilo +
                ", id=" + id +
                '}';
    }
}
