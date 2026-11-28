package Mini.Online.Judge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Mini.Online.Judge.entity.Problem;


public interface ProblemRepository extends JpaRepository<Problem, Long> {
}
