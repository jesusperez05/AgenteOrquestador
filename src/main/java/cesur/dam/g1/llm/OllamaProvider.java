package cesur.dam.g1.llm;

/**
 * Proveedor para un modelo que se ejecuta en local con Ollama.
 */
public class OllamaProvider implements LlmProvider {

    /**
     * Devuelve la URL de Ollama (OLLAMA_BASE_URL o la local por defecto).
     *
     * @return URL base de Ollama
     */
    @Override
    public String baseUrl() {
        return LlmProvider.env("OLLAMA_BASE_URL", "http://localhost:11434/v1");
    }

    /**
     * Ollama no comprueba la clave, así que vale cualquier texto.
     *
     * @return clave ficticia
     */
    @Override
    public String apiKey() {
        return "ollama";
    }

    /**
     * Devuelve el modelo (LLM_MODEL, OLLAMA_MODEL o llama3.2).
     *
     * @return nombre del modelo
     */
    @Override
    public String modelName() {
        return LlmProvider.modelo("OLLAMA_MODEL", "llama3.2");
    }
}
