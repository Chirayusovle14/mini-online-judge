package Mini.Online.Judge.service;

import Mini.Online.Judge.entity.TestCase;
import Mini.Online.Judge.entity.Problem;
import Mini.Online.Judge.repository.TestCaseRepository;
import Mini.Online.Judge.repository.ProblemRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestCaseService {

    private final TestCaseRepository testCaseRepository;
    private final ProblemRepository problemRepository;

    public TestCaseService(
            TestCaseRepository testCaseRepository,
            ProblemRepository problemRepository) {

        this.testCaseRepository = testCaseRepository;
        this.problemRepository = problemRepository;
    }

    // Get all test cases
    public List<TestCase> getAllTestCases() {
        return testCaseRepository.findAll();
    }

    // Get test case by ID
    public TestCase getTestCaseById(Long id) {
        return testCaseRepository.findById(id)
                .orElse(null);
    }

    // Get test cases of a particular problem
    public List<TestCase> getTestCasesByProblem(Long problemId) {
        return testCaseRepository.findByProblemId(problemId);
    }

    // Create test case for a problem
    public TestCase createTestCase(Long problemId, TestCase testCase) {

        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        testCase.setProblem(problem);

        return testCaseRepository.save(testCase);
    }

    // Delete test case
    public void deleteTestCase(Long id) {
        testCaseRepository.deleteById(id);
    }
}