package progresa.ejerciciouserc.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name = "user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @OneToOne(cascade = CascadeType.ALL)
    @JsonManagedReference
    @JoinColumn(name = "id_user_profile")
    private UserProfile userProfile;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
    @JsonManagedReference // evitar los bucles infinitos
    private Set<Post> posts;

    @ManyToOne
    @JoinColumn(name = "rol_id", unique = true)
    private Rol rol;
}
