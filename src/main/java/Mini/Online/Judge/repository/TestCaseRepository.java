package Mini.Online.Judge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Mini.Online.Judge.entity.TestCase;


public interface TestCaseRepository extends JpaRepository<TestCase  , Long> {
     List<TestCase> findByProblemId(Long problemId);
}
