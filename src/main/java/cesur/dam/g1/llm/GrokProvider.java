package cesur.dam.g1.llm;

/**
 * Proveedor para Grok, el modelo de xAI en la nube.
 */
public class GrokProvider implements LlmProvider {

    /**
     * Devuelve la URL de la API de xAI.
     *
     * @return URL base de xAI
     */
    @Override
    public String baseUrl() {
        return "https://api.x.ai/v1";
    }

    /**
     * Devuelve la clave de xAI, que es obligatoria (GROQ_TOKEN).
     *
     * @return clave de la API
     */
    @Override
    public String apiKey() {
        return LlmProvider.requiredEnv("GROQ_TOKEN");
    }

    /**
     * Devuelve el modelo (LLM_MODEL, GROQ_MODEL o grok-3-mini).
     *
     * @return nombre del modelo
     */
    @Override
    public String modelName() {
        return LlmProvider.modelo("GROQ_MODEL", "grok-3-mini");
    }
}
