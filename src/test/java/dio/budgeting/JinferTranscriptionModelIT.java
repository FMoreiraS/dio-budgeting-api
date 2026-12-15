package dio.budgeting;

import com.qxotic.jinfer.spring.ai.JinferTranscriptionModel;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

@SpringBootTest
public class JinferTranscriptionModelIT {
    // TODO: .m4a files still are not decoded properly. They are coming blank.
    @Test
    void mustIdentifyTransactionFromAudio() {
        try (var transcriber = JinferTranscriptionModel.builder()
                .model("mudler/parakeet-cpp-gguf/tdt-0.6b-v3-q8_0.gguf")   // or .modelPath(Path.of("parakeet.gguf"))
                .build()
        ) {
//            FileSystemResource audioResource = new FileSystemResource("speech-test01.wav");
            Resource audioResource = new ClassPathResource("audio/speech-test01.wav");
            String transcription = transcriber.transcribe(audioResource);

            Assertions.assertThat(transcription).contains("pizza");
            System.out.println("Transcription: " + transcription);
        } catch (RuntimeException e) {
            System.err.println("Something went wrong");
            System.err.printf("Exception: %s \nCause: %s\nMsg: %s\n", e.getClass(), e.getCause(), e.getMessage());
        }
    }
}
