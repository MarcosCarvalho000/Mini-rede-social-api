package dev.rede_social.models.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import dev.rede_social.models.Post.Post;
import dev.rede_social.models.followers.Followers;
import dev.rede_social.models.following.Following;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "usuarios")
public class Usuario implements UserDetails {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String nameuser;
    private String email;
    private String password;
    private UsuarioRole role;
    private String bio;
    private String avatarUrl;
    
    @OneToMany(mappedBy = "user")
    @JsonManagedReference
    private List<Followers> followers;
    
    @OneToMany(mappedBy = "user")
    @JsonManagedReference
    private List<Following> following;
    
    @OneToMany(mappedBy = "user")
    @JsonManagedReference
    private List<Post> posts;

    public Usuario(String name, String nameuser, String email, String password) {

        this.name = name;
        this.nameuser = nameuser;
        this.email = email;
        this.password = password;
        this.role = UsuarioRole.USER;
        this.followers = new ArrayList<>();
        this.following = new ArrayList<>();

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this.role == UsuarioRole.ADMIN) return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_USER"));
        else return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
