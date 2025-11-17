package progresa.ejerciciouserc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import progresa.ejerciciouserc.dao.RolRepository;
import progresa.ejerciciouserc.entity.Rol;

import java.util.Optional;

@Service
@Transactional
public class RolService {
    @Autowired
    private RolRepository rolRepository;
    public boolean rolExist(String rolName) {
        return rolRepository.existsByNombre(rolName);
    }
    public void save (Rol rol){
        rolRepository.save(rol);
    }
    public Optional<Rol> getRol(String rol){
        return rolRepository.findByNombre(rol);
    }
}
