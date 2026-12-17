# Plan: Ejercicio 2 — chat por consola con LangChain4j (sin base de datos)

## Objetivo

Conversar con un LLM desde la consola y poder cambiar entre Ollama y Grok tocando una sola línea de `Main`.

## Decisiones

1. **Grok (xAI)**, con la clase `GrokProvider`. Las variables de entorno son las de `AGENTS.md`: `GROQ_TOKEN` y `GROQ_MODEL`.
2. **El proveedor se elige en el código**, con una línea de `Main` (`new OllamaProvider()` / `new GrokProvider()`). `LlmProvider.fromEnv()` queda para más adelante.
3. **Con historial**: `ChatConsola` guarda los mensajes en una `List<ChatMessage>` para que el modelo recuerde la conversación.
4. **`Main` lanza solo el chat**. Las clases de Hibernate no se tocan; al no usarlas, no se conecta a MySQL.
5. **OpenRouter** queda fuera de este ejercicio.

## Clases

Todo con Javadoc breve en español, métodos cortos.

### `cesur.dam.g1.llm.LlmProvider` (interfaz)

- `String baseUrl()`, `String apiKey()`, `String modelName()`.
- `default ChatModel createChatModel()`: construye un `OpenAiChatModel` con esos tres datos (Ollama y xAI tienen una API compatible con OpenAI, así que basta `langchain4j-open-ai`, que ya está en el `pom.xml`).
- Helpers estáticos:
  - `env(nombre, valorPorDefecto)`: lee una variable de entorno; si no existe, devuelve el valor por defecto. `LLM_MODEL`, si existe, tiene prioridad sobre el modelo propio del proveedor.
  - `requiredEnv(nombre)`: lanza una excepción con un mensaje claro si falta la variable.

### `cesur.dam.g1.llm.OllamaProvider`

- URL: `OLLAMA_BASE_URL` (por defecto `http://localhost:11434/v1`).
- Modelo: `OLLAMA_MODEL` (por defecto `llama3.2`).
- Clave: `"ollama"` (cualquier texto vale; Ollama no la comprueba).

### `cesur.dam.g1.llm.GrokProvider`

- URL fija: `https://api.x.ai/v1`.
- Clave: `GROQ_TOKEN` (obligatoria).
- Modelo: `GROQ_MODEL` (por defecto `grok-3-mini`).

### `cesur.dam.g1.chat.ChatConsola`

- El constructor recibe el `ChatModel`.
- `void iniciar()`: el bucle.
  1. Muestra un mensaje de bienvenida ("Escribe 'salir' para terminar").
  2. Lee una línea con `Scanner` y le muestra al usuario el indicador `Tú: `.
  3. Si la línea está vacía, vuelve a pedir. Si es `salir` (sin distinguir mayúsculas y quitando espacios), termina.
  4. Añade el `UserMessage` al historial, llama a `chatModel.chat(historial)` y añade la respuesta (`AiMessage`) al historial.
  5. Imprime `IA: <respuesta>`.
  6. Si la llamada falla (Ollama apagado, clave incorrecta…), muestra el error en una línea y el bucle sigue.

### `Main`

```java
static void main(String[] args) {
    LlmProvider provider = new OllamaProvider();   // ← cambiar a new GrokProvider()
    new ChatConsola(provider.createChatModel()).iniciar();
}
```

## Cómo probarlo (lo hace el usuario en IntelliJ)

- **Ollama**: `docker compose --profile llm up -d` y después `docker exec -it agente-ollama ollama pull llama3.2`. Ejecutar `Main`.
- **Grok**: definir `GROQ_TOKEN` en la configuración de ejecución, cambiar la línea de `Main` y ejecutar.
- Comprobar: responde, recuerda lo dicho antes (si se acepta el punto 3), un error no rompe el bucle y `salir` termina.

## Fuera de alcance

- `OrchestratorAgent`, base de datos, OpenRouter y `fromEnv()`.
- No se compila ni se ejecuta automáticamente (según `AGENTS.md`).
- Al terminar se puede actualizar `AGENTS.md` (estado actual).
