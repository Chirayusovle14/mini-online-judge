package Mini.Online.Judge.controller;

import Mini.Online.Judge.entity.Problem;
import Mini.Online.Judge.service.ProblemService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
public class ProblemController {

    private final ProblemService problemService;

    public ProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }

    // GET all problems
    @GetMapping
    public List<Problem> getAllProblems() {
        return problemService.getAllProblems();
    }

    // GET problem by ID
    @GetMapping("/{id}")
    public Problem getProblemById(@PathVariable Long id) {
        return problemService.getProblemById(id);
    }

    // CREATE problem
    @PostMapping
    public Problem createProblem(@RequestBody Problem problem) {
        return problemService.createProblem(problem);
    }

    // DELETE problem
    @DeleteMapping("/{id}")
    public String deleteProblem(@PathVariable Long id) {

        problemService.deleteProblem(id);

        return "Problem deleted successfully";
    }
}