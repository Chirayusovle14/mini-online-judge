
package Mini.Online.Judge.controller;

import Mini.Online.Judge.dto.AIErrorRequest;
import Mini.Online.Judge.service.AIErrorService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AIErrorController {

    private final AIErrorService aiErrorService;

    public AIErrorController(AIErrorService aiErrorService) {
        this.aiErrorService = aiErrorService;
    }

    @PostMapping("/explain-error")
    public Map<String, String> explainError(
            @RequestBody AIErrorRequest request) {

        String explanation = aiErrorService.explainError(
                request.getCode(),
                request.getErrorMessage()
        );

        return Map.of("explanation", explanation);
    }
}
