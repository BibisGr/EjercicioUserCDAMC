package progresa.ejerciciouserc.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejerciciouserc.entity.Post;

import java.util.List;

public interface PostRepository
        extends JpaRepository<Post, Long> {
    List<Post> findByUserId(Long userId);
}
