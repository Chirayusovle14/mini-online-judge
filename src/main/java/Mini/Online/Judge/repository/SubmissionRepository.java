package Mini.Online.Judge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Mini.Online.Judge.entity.Submission;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
     List<Submission> findByUserId(Long userId);

    List<Submission> findByProblemId(Long problemId);
}
