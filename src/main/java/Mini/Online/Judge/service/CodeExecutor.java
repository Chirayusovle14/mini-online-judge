
package Mini.Online.Judge.service;

import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

@Service
public class CodeExecutor {

    public ExecutionResult executeJavaCode(
            String code,
            String input,
            String expectedOutput) {

        try {
            // 1. Temporary folder
            Path tempDirectory =
                    Files.createTempDirectory("onlinejudge-");

            // 2. Create Solution.java
            Path javaFile =
                    tempDirectory.resolve("Solution.java");

            Files.writeString(javaFile, code);

            // 3. Compile Java code
            ProcessBuilder compileProcess =
                    new ProcessBuilder("javac", "Solution.java");

            compileProcess.directory(tempDirectory.toFile());

            // Merge compiler error output with normal output
            compileProcess.redirectErrorStream(true);

            Process compiler = compileProcess.start();

            // Capture compiler output
            String compilerOutput = new String(
                    compiler.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8
            );

            int exitCode = compiler.waitFor();

            // 4. Compilation error
            if (exitCode != 0) {
                return new ExecutionResult(
                        "COMPILATION_ERROR",
                        compilerOutput
                );
            }

            // 5. Run Java program
            ProcessBuilder runProcess =
                    new ProcessBuilder("java", "Solution");

            runProcess.directory(tempDirectory.toFile());

            Process program = runProcess.start();

            BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(program.getOutputStream())
            );

            writer.write(input);
            writer.newLine();
            writer.flush();
            writer.close();

            // 6. Read output
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(program.getInputStream())
            );

            StringBuilder output = new StringBuilder();

            String line;

            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            program.waitFor();

            String actualOutput = output.toString().trim();

            // 7. Compare expected and actual output
            if (actualOutput.equals(expectedOutput.trim())) {
                return new ExecutionResult("ACCEPTED", null);
            }

            return new ExecutionResult("WRONG_ANSWER", null);

        } catch (Exception e) {

            return new ExecutionResult(
                    "ERROR",
                    e.getMessage()
            );
        }
    }
}
