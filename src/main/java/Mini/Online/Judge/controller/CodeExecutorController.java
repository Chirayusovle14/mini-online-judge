package Mini.Online.Judge.controller;

import Mini.Online.Judge.service.CodeExecutor;
import Mini.Online.Judge.service.ExecutionResult;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/execute")
public class CodeExecutorController {

    private final CodeExecutor codeExecutor;

    public CodeExecutorController(CodeExecutor codeExecutor) {
        this.codeExecutor = codeExecutor;
    }

    @PostMapping
    public ExecutionResult execute(@RequestBody String code) {
  String input = "2 3";
        String expectedOutput = "5";

        return codeExecutor.executeJavaCode(
                code,
                input,
                expectedOutput
        );
    }
    
}