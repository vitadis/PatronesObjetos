package disenioCreacional.Builder.ejer1;

public class Demo {

    public static void prueba_ejercicio1_builder() {
        // Caso válido con todos los atributos
        HttpRequest hr = new HttpRequest.HttpRequestBuilder(
                "https://diccionary.com", HttpRequest.Metodo.POST)
                .conBody("Ejemplo de body")
                .conHeaders("Ejemplo de headers")
                .conQueryParams("Ejemplo de params")
                .conTimeOut(12)
                .conIntentos(10)
                .build();

        // Caso válido con solo lo esencial
        HttpRequest hr2 = new HttpRequest.HttpRequestBuilder(
                "url.com", HttpRequest.Metodo.GET
        ).build();

        System.out.printf("Primer Objeto:\n%s\nSegundo Objeto:\n%s\n", hr, hr2);

        // Caso inválido (GET con body -> lanza excepción)
        try {
            HttpRequest hrInvalido = new HttpRequest.HttpRequestBuilder(
                    "https://diccionary.com", HttpRequest.Metodo.GET)
                    .conBody("Body no permitido en GET")
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("Validación correcta: " + e.getMessage());
        }
    }
}