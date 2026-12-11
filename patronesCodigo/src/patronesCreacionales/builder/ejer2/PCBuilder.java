package patronesCreacionales.builder.ejer2;

public interface PCBuilder {
    void reset();

    void setPlaca(String modelo);

    void setProcesador(String modelo);

    void setRAM(String modelo);

    void setGPU(String modelo);

    void setAlmacenamiento(String modelo);

    void setFuente(String modelo);
}