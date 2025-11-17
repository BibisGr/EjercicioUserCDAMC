package progresa.ejerciciouserc.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejerciciouserc.entity.Rol;

import java.lang.classfile.Opcode;
import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {
    boolean existsByNombre(String nombre);

    Optional<Rol> findByNombre(String nombre);
}
