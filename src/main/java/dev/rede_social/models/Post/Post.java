package dev.rede_social.models.Post;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import dev.rede_social.models.User.Usuario;
import jakarta.persistence.ElementCollection;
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
@Getter
@Setter
@NoArgsConstructor
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String content;
    private String visibility;
    @ElementCollection
    private List<Long> likes;
    @ElementCollection
    private List<Long> comments;
    private Date createdAt;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    @JsonBackReference
    private Usuario user;

    public Post(String content, String visibility, Date createdAt, Usuario user) {
        this.content = content;
        this.visibility = visibility;
        this.createdAt = createdAt;
        this.user = user;
        this.likes = new ArrayList<>();
        this.comments = new ArrayList<>();

    }

    public void addLike(Long id) {
        likes.add(id);
    }
    public boolean removeLike(Long id) {
        return likes.remove(id);
    }

    public void addComment(Long id) {
        comments.add(id);
    }
    public boolean removeComment(Long id) {
        return comments.remove(id);
    }
}
