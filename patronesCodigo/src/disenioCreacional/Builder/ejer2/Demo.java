package disenioCreacional.Builder.ejer2;

public class Demo {

    public static void prueba_ejercicio2_builder() {
        Director director = new Director();

        // ordenadores
        ComputadoraBuilder cb = new ComputadoraBuilder();
        director.construirPCOficina(cb);
        Computadora pcTradicional = cb.getResult();

        ComputadoraBuilder cb1 = new ComputadoraBuilder();
        director.construirPCGamerUltra(cb1);
        Computadora pcGaming = cb1.getResult();

        // manuales
        FichaTecnicaBuilder ftb = new FichaTecnicaBuilder();
        director.construirPCOficina(ftb);
        FichaTecnica manualTradicional = ftb.getResult();

        FichaTecnicaBuilder ftb1 = new FichaTecnicaBuilder();
        director.construirPCGamerUltra(ftb1);
        FichaTecnica manualGaming = ftb1.getResult();

        System.out.printf("Ordenador Tradicional: %s\nOrdenador Gaming: %s\nManual Tradicional:\n%s\nManual Gaming:\n%s\n",
                pcTradicional, pcGaming, manualTradicional, manualGaming);
    }
}