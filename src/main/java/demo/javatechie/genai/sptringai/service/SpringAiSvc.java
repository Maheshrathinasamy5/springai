package demo.javatechie.genai.sptringai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class SpringAiSvc {
    private final ChatClient chatClient;
    public SpringAiSvc(@Qualifier("googleGenAiChatModel") ChatModel chatModel) {
        this.chatClient=ChatClient.builder(chatModel).build();
    }

    public String openAiLLM(String promptMessage) {
        Prompt prompt = new Prompt(promptMessage);
        return chatClient.prompt(prompt).call().content();
    }
}
