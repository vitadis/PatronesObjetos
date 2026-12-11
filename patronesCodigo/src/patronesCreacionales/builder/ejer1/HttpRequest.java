package patronesCreacionales.builder.ejer1;

public final class HttpRequest {

    public enum Metodo {
        GET, POST, OTRO
    }

    // Atributos
    private final String url;
    private final Metodo metodo;
    private final String headers;
    private final String queryParams;
    private final String body;
    private final int timeout;
    private final int intentos;

    // Constructor privado
    private HttpRequest(HttpRequestBuilder builder) {
        this.url = builder.url;
        this.metodo = builder.metodo;
        this.headers = builder.headers;
        this.queryParams = builder.queryParams;
        this.body = builder.body;
        this.timeout = builder.timeout;
        this.intentos = builder.intentos;
    }

    // Getters
    public String getUrl() {
        return url;
    }

    public Metodo getMetodo() {
        return metodo;
    }

    public String getHeaders() {
        return headers;
    }

    public String getQueryParams() {
        return queryParams;
    }

    public String getBody() {
        return body;
    }

    public int getTimeout() {
        return timeout;
    }

    public int getIntentos() {
        return intentos;
    }

    @Override
    public String toString() {
        return "HttpRequest{" +
                "url='" + url + '\'' +
                ", metodo=" + metodo +
                ", headers='" + headers + '\'' +
                ", queryParams='" + queryParams + '\'' +
                ", body='" + body + '\'' +
                ", timeout=" + timeout +
                ", intentos=" + intentos +
                '}';
    }

    // Builder
    public static class HttpRequestBuilder {

        // Atributos
        private final String url;
        private final Metodo metodo;
        private String headers;
        private String queryParams;
        private String body;
        private int timeout;
        private int intentos;

        // Constructor
        public HttpRequestBuilder(String url, Metodo metodo) {
            this.url = url;
            this.metodo = metodo;
        }

        // Métodos encadenados
        public HttpRequestBuilder conHeaders(String headers) {
            this.headers = headers;
            return this;
        }

        public HttpRequestBuilder conQueryParams(String queryParams) {
            this.queryParams = queryParams;
            return this;
        }

        public HttpRequestBuilder conBody(String body) {
            this.body = body;
            return this;
        }

        public HttpRequestBuilder conTimeOut(int timeOut) {
            this.timeout = timeOut;
            return this;
        }

        public HttpRequestBuilder conIntentos(int intentos) {
            this.intentos = intentos;
            return this;
        }

        // Validación y construcción
        public HttpRequest build() {
            if (url == null || url.isBlank()) {
                throw new IllegalStateException("La URL es obligatoria.");
            }
            if (metodo == null) {
                throw new IllegalStateException("El método es obligatorio.");
            }
            if (metodo == Metodo.GET && body != null && !body.isBlank()) {
                throw new IllegalStateException("Una petición GET no puede incluir body.");
            }
            if (timeout < 0 || intentos < 0) {
                throw new IllegalStateException("Timeout e intentos no pueden ser negativos.");
            }

            return new HttpRequest(this);
        }
    }
}