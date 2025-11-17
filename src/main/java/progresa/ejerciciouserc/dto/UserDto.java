package progresa.ejerciciouserc.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import progresa.ejerciciouserc.entity.Post;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private String nombre;
    private Set<Post> posts;
    private String nickname;
    private String rol;
}

// estructura del JSON con DTO
//    {
//        "nombre":"Jose Luis Glez Perez";
//        "userProfileDTO":{
//                            "nickname":"Joselu39"
//                            };
//    }
//estructura del JSON sin DTO
//    {
//        "nombre":"Jose Luis Glez Perez";
//        "nickname":"Joselu39"
//    }
