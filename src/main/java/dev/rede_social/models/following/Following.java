package dev.rede_social.models.following;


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
@Table(name = "following")
@Getter
@Setter
@NoArgsConstructor
public class Following {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    @JsonBackReference
    private Usuario user;

    private Long userFollowing;

    public Following(Usuario user, Long userFollowing) {
        this.user = user;
        this.userFollowing = userFollowing;
    }
}
