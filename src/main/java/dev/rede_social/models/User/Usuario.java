package dev.rede_social.models.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
    @ElementCollection
    private List<Long> followers;
    @ElementCollection
    private List<Long> following;
    @ElementCollection
    private List<Long> posts;

    public Usuario(String name, String nameuser, String email, String password) {

        this.name = name;
        this.nameuser = nameuser;
        this.email = email;
        this.password = password;
        this.role = UsuarioRole.USER;
        this.followers = new ArrayList<>();
        this.following = new ArrayList<>();
        this.posts = new ArrayList<>();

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

    public int getFollowersCount() {
        return followers.size();
    }
    public int getFollowingCount() {
        return following.size();
    }
    public int getPostsCount() {
        return posts.size();
    }

    public void addFollower(Long idFollower) {
        followers.add(idFollower);
    }
    public void addFollowing(Long idFollowing) {
        following.add(idFollowing);
    }
    public void addPost(Long idPost) {
        posts.add(idPost);
    }
    public boolean delFollower(Long id) {
        return followers.remove(id);
    }
    public boolean delFollowing(Long id) {
        return following.remove(id);
    }
    public boolean delPost(Long id) {
        return posts.remove(id);
    }
}
