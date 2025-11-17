package progresa.ejerciciouserc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import progresa.ejerciciouserc.dao.PostRepository;
import progresa.ejerciciouserc.entity.Post;

import java.util.List;

@Service
@Transactional
public class PostService {
    @Autowired
    private PostRepository postRepository;

    public List<Post> findAllByUserId(Long userId) {
        return postRepository.findByUserId(userId);
    }
    public boolean findById(long idPost){
        return postRepository.findById(idPost).isPresent();
    }
    public void deleteById(long idPost){
        postRepository.deleteById(idPost);
    }
    public void save(Post post){
        postRepository.save(post);
    }
}
