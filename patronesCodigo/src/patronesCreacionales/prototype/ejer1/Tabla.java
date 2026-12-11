package patronesCreacionales.prototype.ejer1;

public class Tabla implements ElementoGrafico{
    private Estilo estilo;
    private int id;
    public Tabla(int id,Estilo estilo) {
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
        return new Tabla(this.id,this.estilo);
    }

    @Override
    public String toString() {
        return "Tabla{" +
                "estilo=" + estilo +
                ", id=" + id +
                '}';
    }
}
