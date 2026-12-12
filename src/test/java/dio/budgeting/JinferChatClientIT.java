package dio.budgeting;

import com.qxotic.jinfer.spring.ai.JinferChatModel;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class JinferChatClientIT {

    @Test
    void mustExecuteSumWhenPrompted() {
//        var chatClient = ChatClient.builder(chatModel).defaultSystem("You are a budgeting assistant").build();
        var chatClient = ChatClient
                .builder(JinferChatModel.builder().model("unsloth/gemma-4-E2B-it-GGUF:Q8_0").build())
                .defaultSystem("You are a budgeting assistant")
                .build();

        var response = chatClient
                .prompt("I want to know how much I spent tonight. I bough two burgers for 10 each, fries for 7, and a juice can for 5")
                .call().content();

        Assertions.assertThat(response).contains("32");
        System.out.println(response);
    }
}
