package dio.budgeting;

import com.qxotic.jinfer.spring.ai.JinferChatModel;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class JinferChatModelIT {

    @Test
    void generateExampleOfExpenseRecord() {
        var chatModel = JinferChatModel.builder()
                .model("unsloth/gemma-4-E2B-it-GGUF:Q8_0")
                .build();

        var response = chatModel.call(
                "Generate a budgeting record, with expense description, value in dollar, and place"
        );

        Assertions.assertThat(response).isNotEmpty();
        System.out.println(response);
        chatModel.close();
    }

}
