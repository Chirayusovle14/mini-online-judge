package Mini.Online.Judge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Mini.Online.Judge.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
