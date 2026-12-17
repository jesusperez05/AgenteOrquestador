package cesur.dam.g1.chat;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Chat por consola con un modelo de lenguaje.
 * Guarda el historial para que el modelo recuerde la conversación.
 */
public class ChatConsola {

    private final ChatModel chatModel;

    private final List<ChatMessage> historial = new ArrayList<>();

    /**
     * Crea el chat con el modelo indicado y le da sus instrucciones iniciales.
     *
     * @param chatModel modelo con el que se conversa
     */
    public ChatConsola(ChatModel chatModel) {
        this.chatModel = chatModel;
        historial.add(SystemMessage.from("Eres un asistente útil. Responde en español y de forma breve."));
    }

    /**
     * Bucle del chat: lee lo que escribe el usuario y muestra la respuesta
     * hasta que escribe "salir".
     */
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Chat iniciado. Escribe 'salir' para terminar.");
        while (true) {
            System.out.print("Tú: ");
            String texto = scanner.nextLine().trim();
            if (texto.equalsIgnoreCase("salir")) {
                break;
            }
            if (!texto.isEmpty()) {
                System.out.println("IA: " + responder(texto));
            }
        }
        System.out.println("¡Hasta luego!");
    }

    /**
     * Envía el mensaje junto con el historial y guarda la respuesta.
     * Si falla la llamada, devuelve el error para que el chat siga.
     *
     * @param texto mensaje del usuario
     * @return respuesta del modelo o un mensaje de error
     */
    private String responder(String texto) {
        UserMessage pregunta = UserMessage.from(texto);
        try {
            List<ChatMessage> mensajes = new ArrayList<>(historial);
            mensajes.add(pregunta);
            AiMessage respuesta = chatModel.chat(mensajes).aiMessage();
            historial.add(pregunta);
            historial.add(respuesta);
            return respuesta.text();
        } catch (RuntimeException e) {
            return "(error al llamar al modelo: " + e.getMessage() + ")";
        }
    }
}
