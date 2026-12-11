package patronesCreacionales.builder.ejer2;

public class Director {

    // Receta PC Oficina / Tradicional
    public void construirPCOficina(PCBuilder builder) {
        if (builder == null) return;

        builder.reset();
        builder.setPlaca("ASUS Prime B550M");
        builder.setProcesador("AMD Ryzen 5 5600G");
        builder.setRAM("16GB DDR4 3200MHz");
        builder.setAlmacenamiento("SSD NVMe 512GB");
        builder.setFuente("Corsair CV550 550W Bronze");
    }

    // Receta PC Gamer Ultra
    public void construirPCGamerUltra(PCBuilder builder) {
        if (builder == null) return;

        builder.reset();
        builder.setPlaca("ASUS ROG Maximus Z790");
        builder.setProcesador("Intel Core i9-14900K");
        builder.setRAM("64GB DDR5 6000MHz");
        builder.setGPU("NVIDIA RTX 4090 24GB");
        builder.setAlmacenamiento("SSD NVMe Gen4 2TB");
        builder.setFuente("Seasonic Prime 1000W Platinum");
    }
}