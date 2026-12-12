package dio.budgeting;

import com.qxotic.jinfer.spring.ai.JinferTranscriptionModel;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.FileSystemResource;

@SpringBootTest
public class JinferTranscriptionModelIT {
    // TODO: test failing: audio file is not found. Maybe it is a permission problem (root priv.?)
    @Test
    void mustIdentifyTransactionFromAudio() {
        try (var transcriber = JinferTranscriptionModel.builder()
                .model("mudler/parakeet-cpp-gguf/tdt-0.6b-v3-q8_0.gguf")   // or .modelPath(Path.of("parakeet.gguf"))
                .build()
        ) {
            System.out.println(transcriber
//                    .transcribe(new FileSystemResource("audio/recording-1.m4a")));
//                    .transcribe(new FileSystemResource("audio/spentWithPizza.m4a")));
                    .transcribe(new FileSystemResource("spentWithPizza.m4a")));
//                    .transcribe(new ClassPathResource("spentWithPizza.m4a")));
        } catch (RuntimeException e) {
            System.err.println("Something went wrong");
            System.err.printf("Exception: %s \nCause: %s\nMsg: %s", e.getClass(), e.getCause(), e.getMessage());
//            e.printStackTrace();
        }
    }
}
