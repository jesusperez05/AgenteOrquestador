package cesur.dam.g1.llm;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

/**
 * Proveedor de un modelo de lenguaje (LLM).
 * Cada implementación solo indica la URL, la clave y el modelo; el ChatModel
 * se crea igual para todos porque usan una API compatible con OpenAI.
 */
public interface LlmProvider {

    /**
     * Devuelve la URL base de la API del proveedor.
     *
     * @return URL base
     */
    String baseUrl();

    /**
     * Devuelve la clave de la API.
     *
     * @return clave de la API
     */
    String apiKey();

    /**
     * Devuelve el nombre del modelo que se va a usar.
     *
     * @return nombre del modelo
     */
    String modelName();

    /**
     * Crea el ChatModel con los datos de este proveedor.
     *
     * @return ChatModel listo para usar
     */
    default ChatModel createChatModel() {
        return OpenAiChatModel.builder()
                .baseUrl(baseUrl())
                .apiKey(apiKey())
                .modelName(modelName())
                .build();
    }

    /**
     * Lee una variable de entorno o devuelve un valor por defecto si no existe.
     *
     * @param nombre         nombre de la variable
     * @param valorPorDefecto valor que se usa si la variable no está definida
     * @return valor de la variable o el valor por defecto
     */
    static String env(String nombre, String valorPorDefecto) {
        String valor = System.getenv(nombre);
        if (valor == null || valor.isBlank()) {
            return valorPorDefecto;
        }
        return valor;
    }

    /**
     * Lee una variable de entorno obligatoria.
     *
     * @param nombre nombre de la variable
     * @return valor de la variable
     * @throws IllegalStateException si la variable no está definida
     */
    static String requiredEnv(String nombre) {
        String valor = env(nombre, null);
        if (valor == null) {
            throw new IllegalStateException(
                    "Falta la variable de entorno " + nombre + ". Defínela antes de ejecutar la app.");
        }
        return valor;
    }

    /**
     * Elige el modelo: LLM_MODEL tiene prioridad sobre la variable del proveedor.
     *
     * @param variableProveedor variable con el modelo del proveedor (por ejemplo OLLAMA_MODEL)
     * @param modeloPorDefecto  modelo que se usa si no hay ninguna variable definida
     * @return nombre del modelo
     */
    static String modelo(String variableProveedor, String modeloPorDefecto) {
        return env("LLM_MODEL", env(variableProveedor, modeloPorDefecto));
    }
}
