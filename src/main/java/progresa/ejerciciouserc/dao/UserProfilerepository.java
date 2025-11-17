package progresa.ejerciciouserc.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejerciciouserc.entity.UserProfile;

public interface UserProfilerepository extends JpaRepository<UserProfile, Long> {
    boolean existsByNickname(String nickname);
}
