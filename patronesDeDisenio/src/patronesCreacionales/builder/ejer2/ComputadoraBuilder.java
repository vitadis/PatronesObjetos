package patronesCreacionales.builder.ejer2;

public class ComputadoraBuilder implements PCBuilder {

    // Atributos
    private Computadora computadora;

    // Constructor
    public ComputadoraBuilder() {
        this.reset();
    }

    @Override
    public void reset() {
        this.computadora = new Computadora();
    }

    @Override
    public void setPlaca(String modelo) {
        computadora.setPlaca(modelo);
    }

    @Override
    public void setProcesador(String modelo) {
        computadora.setProcesador(modelo);
    }

    @Override
    public void setRAM(String modelo) {
        computadora.setRam(modelo);
    }

    @Override
    public void setGPU(String modelo) {
        computadora.setGpu(modelo);
    }

    @Override
    public void setAlmacenamiento(String modelo) {
        computadora.setAlmacenamiento(modelo);
    }

    @Override
    public void setFuente(String modelo) {
        computadora.setFuente(modelo);
    }

    // Resultado
    public Computadora getResult() {
        Computadora producto = this.computadora;
        this.reset();
        return producto;
    }
}