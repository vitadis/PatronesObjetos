package patronesCreacionales.builder.ejer2;

public class FichaTecnicaBuilder implements PCBuilder {

    // Atributos
    private StringBuilder documento;

    // Constructor
    public FichaTecnicaBuilder() {
        this.reset();
    }

    @Override
    public void reset() {
        this.documento = new StringBuilder("=== FICHA TÉCNICA DEL EQUIPO ===\n");
    }

    @Override
    public void setPlaca(String modelo) {
        documento.append("- Placa Base: ").append(modelo).append(" (Garantía: 3 años)\n");
    }

    @Override
    public void setProcesador(String modelo) {
        documento.append("- Procesador: ").append(modelo).append(" (Mantenimiento: cambiar pasta térmica cada 2 años)\n");
    }

    @Override
    public void setRAM(String modelo) {
        documento.append("- Memoria RAM: ").append(modelo).append(" (Garantía: de por vida)\n");
    }

    @Override
    public void setGPU(String modelo) {
        documento.append("- Tarjeta Gráfica: ").append(modelo).append(" (Mantenimiento: limpiar ventiladores cada 6 meses)\n");
    }

    @Override
    public void setAlmacenamiento(String modelo) {
        documento.append("- Almacenamiento: ").append(modelo).append(" (Garantía: 5 años)\n");
    }

    @Override
    public void setFuente(String modelo) {
        documento.append("- Fuente de Poder: ").append(modelo).append(" (Garantía: 5 años - No abrir)\n");
    }

    // Resultado
    public FichaTecnica getResult() {
        FichaTecnica ficha = new FichaTecnica(documento.toString());
        this.reset();
        return ficha;
    }
}