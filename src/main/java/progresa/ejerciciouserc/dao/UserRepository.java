package progresa.ejerciciouserc.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejerciciouserc.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
}
