package Mini.Online.Judge.controller;

import Mini.Online.Judge.entity.TestCase;
import Mini.Online.Judge.service.TestCaseService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/testcases")
public class TestCaseController {

    private final TestCaseService testCaseService;

    public TestCaseController(TestCaseService testCaseService) {
        this.testCaseService = testCaseService;
    }

    // Get all test cases
    @GetMapping
    public List<TestCase> getAllTestCases() {
        return testCaseService.getAllTestCases();
    }

    // Get test case by ID
    @GetMapping("/{id}")
    public TestCase getTestCaseById(@PathVariable Long id) {
        return testCaseService.getTestCaseById(id);
    }

    // Get all test cases of a particular problem
    @GetMapping("/problem/{problemId}")
    public List<TestCase> getTestCasesByProblem(
            @PathVariable Long problemId) {

        return testCaseService.getTestCasesByProblem(problemId);
    }

    // Create test case for a problem
    @PostMapping("/problem/{problemId}")
    public TestCase createTestCase(
            @PathVariable Long problemId,
            @RequestBody TestCase testCase) {

        return testCaseService.createTestCase(problemId, testCase);
    }

    // Delete test case
    @DeleteMapping("/{id}")
    public String deleteTestCase(@PathVariable Long id) {

        testCaseService.deleteTestCase(id);

        return "Test case deleted successfully";
    }
}