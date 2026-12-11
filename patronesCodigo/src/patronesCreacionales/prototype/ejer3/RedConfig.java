package patronesCreacionales.prototype.ejer3;

public class RedConfig {
    private int puerto;
    private String host;

    public RedConfig(int puerto, String host) {
        this.puerto = puerto;
        this.host = host;
    }

    // constructor de copia
    public RedConfig(RedConfig otra) {
        this.puerto = otra.puerto;
        this.host = otra.host;
    }

    public int getPuerto() {
        return puerto;
    }

    public void setPuerto(int puerto) {
        this.puerto = puerto;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    @Override
    public String toString() {
        return "RedConfig{" +
                "puerto=" + puerto +
                ", host='" + host + '\'' +
                '}';
    }
}