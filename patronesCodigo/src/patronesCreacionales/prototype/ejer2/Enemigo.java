package patronesCreacionales.prototype.ejer2;

import java.util.ArrayList;
import java.util.List;

public class Enemigo implements EnemigoPrototype {
    private String nombre;
    private int vida;
    private int ataque;
    private Posicion posicion;
    private List<String> habilidades;

    public Enemigo(String nombre, int vida, int ataque, Posicion posicion, List<String> habilidades) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.posicion = (posicion != null) ? new Posicion(posicion) : new Posicion(0, 0);
        this.habilidades = (habilidades != null) ? new ArrayList<>(habilidades) : new ArrayList<>();
    }

    // Constructor de copia: garantiza copia profunda (Deep Copy)
    protected Enemigo(Enemigo prototipo) {
        this.nombre = prototipo.nombre;
        this.vida = prototipo.vida;
        this.ataque = prototipo.ataque;
        this.posicion = new Posicion(prototipo.posicion);       // Nuevo objeto Posicion en memoria
        this.habilidades = new ArrayList<>(prototipo.habilidades); // Nueva lista independiente en memoria
    }

    @Override
    public Enemigo clonar() {
        return new Enemigo(this);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public List<String> getHabilidades() {
        return habilidades;
    }

    @Override
    public String toString() {
        return "Enemigo{" +
                "nombre='" + nombre + '\'' +
                ", vida=" + vida +
                ", ataque=" + ataque +
                ", posicion=" + posicion +
                ", habilidades=" + habilidades +
                '}';
    }
}