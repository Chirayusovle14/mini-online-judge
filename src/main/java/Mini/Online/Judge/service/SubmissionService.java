package Mini.Online.Judge.service;

import Mini.Online.Judge.entity.Problem;
import Mini.Online.Judge.entity.Submission;
import Mini.Online.Judge.entity.SubmissionStatus;
import Mini.Online.Judge.entity.TestCase;
import Mini.Online.Judge.entity.User;

import Mini.Online.Judge.repository.ProblemRepository;
import Mini.Online.Judge.repository.SubmissionRepository;
import Mini.Online.Judge.repository.TestCaseRepository;
import Mini.Online.Judge.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;
    private final ProblemRepository problemRepository;
    private final TestCaseRepository testCaseRepository;
    private final CodeExecutor codeExecutor;

    public SubmissionService(
            SubmissionRepository submissionRepository,
            UserRepository userRepository,
            ProblemRepository problemRepository,
            TestCaseRepository testCaseRepository,
            CodeExecutor codeExecutor) {

        this.submissionRepository = submissionRepository;
        this.userRepository = userRepository;
        this.problemRepository = problemRepository;
        this.testCaseRepository = testCaseRepository;
        this.codeExecutor = codeExecutor;
    }

    public Submission createSubmission(
            Long userId,
            Long problemId,
            Submission submission) {

        // 1. User find karo
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // 2. Problem find karo
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() ->
                        new RuntimeException("Problem not found"));

        // 3. Submission me user aur problem set karo
        submission.setUser(user);
        submission.setProblem(problem);

        // 4. Initially PENDING
        submission.setStatus(SubmissionStatus.PENDING);
        submission.setSubmittedAt(LocalDateTime.now());

        // 5. DB me submission save karo
        Submission savedSubmission =
                submissionRepository.save(submission);

        // 6. Problem ke test cases DB se lao
        List<TestCase> testCases =
                testCaseRepository.findByProblemId(problemId);

        // 7. Har test case run karo
        for (TestCase testCase : testCases) {

           ExecutionResult result = codeExecutor.executeJavaCode(
        submission.getCode(),
        testCase.getInput(),
        testCase.getExpectedOutput()
);

            // 8. Wrong Answer
            if (result.getStatus().equals("WRONG_ANSWER")) {

    savedSubmission.setStatus(
            SubmissionStatus.WRONG_ANSWER
    );

    return submissionRepository.save(savedSubmission);
}

if (result.getStatus().equals("COMPILATION_ERROR")) {

    savedSubmission.setStatus(
            SubmissionStatus.COMPILATION_ERROR
    );

    savedSubmission.setErrorMessage(
            result.getErrorMessage()
    );

    return submissionRepository.save(savedSubmission);
}

if (result.getStatus().equals("TIME_LIMIT_EXCEEDED")) {

    savedSubmission.setStatus(
            SubmissionStatus.TIME_LIMIT_EXCEEDED
    );

    return submissionRepository.save(savedSubmission);
}
        }

        // 11. Agar saare test cases pass hue
        savedSubmission.setStatus(
                SubmissionStatus.ACCEPTED
        );

        return submissionRepository.save(savedSubmission);
    }
    public List<Submission> getSubmissionsByUser(Long userId) {

    return submissionRepository.findByUserId(userId);
}
}