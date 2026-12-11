package patronesCreacionales.builder.ejer2;

public class Computadora {

    // Atributos
    private String placa;
    private String procesador;
    private String ram;
    private String gpu;
    private String almacenamiento;
    private String fuente;

    // Getters y Setters
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public String getGpu() {
        return gpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public String getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    @Override
    public String toString() {
        return "Computadora{" + "placa='" + placa + '\'' + ", procesador='" + procesador + '\'' + ", ram='" + ram + '\'' + ", gpu='" + (gpu != null ? gpu : "Integrada") + '\'' + ", almacenamiento='" + almacenamiento + '\'' + ", fuente='" + fuente + '\'' + '}';
    }
}