package patronesCreacionales.prototype.ejer3;

import java.util.HashMap;
import java.util.Map;

public class ConfiguracionServidor implements Cloneable {
    private RedConfig redConfig;
    private Map<String, String> variablesEntorno;

    public ConfiguracionServidor(RedConfig redConfig, Map<String, String> variablesEntorno) {
        this.redConfig = (redConfig != null) ? new RedConfig(redConfig) : new RedConfig(80, "0.0.0.0");
        this.variablesEntorno = (variablesEntorno != null) ? new HashMap<>(variablesEntorno) : new HashMap<>();
    }

    public RedConfig getRedConfig() {
        return redConfig;
    }

    public void setRedConfig(RedConfig redConfig) {
        this.redConfig = redConfig;
    }

    public Map<String, String> getVariablesEntorno() {
        return variablesEntorno;
    }

    public void setVariablesEntorno(Map<String, String> variablesEntorno) {
        this.variablesEntorno = variablesEntorno;
    }

    @Override
    public ConfiguracionServidor clone() {
        try {
            ConfiguracionServidor copia = (ConfiguracionServidor) super.clone();
            // copia profunda
            copia.redConfig = new RedConfig(this.redConfig);
            copia.variablesEntorno = new HashMap<>(this.variablesEntorno);
            return copia;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "ConfiguracionServidor{" +
                "redConfig=" + redConfig +
                ", variablesEntorno=" + variablesEntorno +
                '}';
    }
}