package progresa.ejerciciouserc.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name = "rol")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Rol {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

     @Column(name = "nombre")
    private String nombre;

     @OneToMany(cascade = CascadeType.ALL, mappedBy = "rol")
    @JsonIgnore
    private List<User> users;
}
