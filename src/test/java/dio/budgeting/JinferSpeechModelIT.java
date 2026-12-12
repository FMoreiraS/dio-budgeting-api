package dio.budgeting;

import com.qxotic.jinfer.spring.ai.JinferSpeechModel;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class JinferSpeechModelIT {

    @Test
    void generateAnswerFromText() throws IOException {
        var speechModel = JinferSpeechModel.builder()
                .model("remixerdec/Inflect-Nano-v2-GGUF:Q8_0")
                .companion("lexicon", "remixerdec/Inflect-Nano-v2-GGUF/lexicon.bin")
                .build();

        byte[] response = speechModel.call("You spent 150 dollars with groceries this month.");
//        Path responseFile = Files.createTempFile("response", ".mp3");
        Path responseFile = Files.createFile(Path.of("generated-audio/audio.mp3"));
        Files.write(responseFile, response);
        System.out.println(responseFile.toAbsolutePath());
        speechModel.close();
    }
}
