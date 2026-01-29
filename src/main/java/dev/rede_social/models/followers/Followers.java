package dev.rede_social.models.followers;

import com.fasterxml.jackson.annotation.JsonBackReference;

import dev.rede_social.models.User.Usuario;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "followers")
@Getter
@Setter
@NoArgsConstructor
public class Followers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne()
    @JsonBackReference
    @JoinColumn(name = "usuario_id")
    private Usuario user;

    private Long userFollower;

    public Followers(Usuario user, Long userFollower) {
        this.user = user;
        this.userFollower = userFollower;
    }
}
