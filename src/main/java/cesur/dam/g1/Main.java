package cesur.dam.g1;

import cesur.dam.g1.chat.ChatConsola;
import cesur.dam.g1.llm.GrokProvider;
import cesur.dam.g1.llm.LlmProvider;
import cesur.dam.g1.llm.OllamaProvider;

/**
 * Aplicación de chat por consola con un modelo de lenguaje.
 */
public class Main {

    /**
     * Crea el modelo del proveedor elegido y arranca el chat.
     * Para usar Grok, cambia la primera línea por {@code new GrokProvider()}.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    static void main(String[] args) {
        LlmProvider provider = new OllamaProvider(); // o: new GrokProvider()
        new ChatConsola(provider.createChatModel()).iniciar();
    }
}
