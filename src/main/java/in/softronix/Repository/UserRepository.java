package in.softronix.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.softronix.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
