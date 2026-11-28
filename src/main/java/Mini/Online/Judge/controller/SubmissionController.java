package Mini.Online.Judge.controller;

import Mini.Online.Judge.entity.Submission;
import Mini.Online.Judge.service.SubmissionService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    // Get all submissions
    // @GetMapping
    // public List<Submission> getAllSubmissions() {
    //     return submissionService.getAllSubmissions();
    // }

    // // Get submission by ID
    // @GetMapping("/{id}")
    // public Submission getSubmissionById(@PathVariable Long id) {
    //     return submissionService.getSubmissionById(id);
    // }

    // Create submission
    @PostMapping("/user/{userId}/problem/{problemId}")
    public Submission createSubmission(
            @PathVariable Long userId,
            @PathVariable Long problemId,
            @RequestBody Submission submission) {

        return submissionService.createSubmission(
                userId,
                problemId,
                submission
        );
    }

    // Get submissions of a user
    @GetMapping("/user/{userId}")
    public List<Submission> getSubmissionsByUser(
            @PathVariable Long userId) {

        return submissionService.getSubmissionsByUser(userId);
    }

    // Get submissions of a problem
    // @GetMapping("/problem/{problemId}")
    // public List<Submission> getSubmissionsByProblem(
    //         @PathVariable Long problemId) {

    //     return submissionService.getSubmissionsByProblem(problemId);
    // }

    // Delete submission
    // @DeleteMapping("/{id}")
    // public String deleteSubmission(@PathVariable Long id) {

    //     submissionService.deleteSubmission(id);

    //     return "Submission deleted successfully";
    // }
}