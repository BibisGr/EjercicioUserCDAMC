package progresa.ejerciciouserc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import progresa.ejerciciouserc.dao.UserProfilerepository;
import progresa.ejerciciouserc.dao.UserRepository;
import progresa.ejerciciouserc.entity.User;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserProfilerepository userProfilerepository;
    // lista todos los users
    public List<User> list() {
        return userRepository.findAll();
    }
    //pregunta si el nickname ya existe
    public boolean existsByNickname(String nickname){
        return userProfilerepository.existsByNickname(nickname);
    }
    public Optional<User> findById(Long id){
        return userRepository.findById(id);
    }
    public boolean existsById(Long id){
        return userRepository.existsById(id);
    }
    public void create(User user){
        userRepository.save(user);
    }
    public void delete(Long id){
        userRepository.deleteById(id);
    }
    public void update(User newUser){
        userRepository.save(newUser);
    }

}
