package dev.rede_social.models.Comment;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String content;
    private Long author;
    private Date creadtedAt;
    private Long idPost;
    @ElementCollection
    private List<Long> likes;

    public Comment(String content, Long author, Date creadtedAt, Long idPost) {
        this.content = content;
        this.author = author;
        this.creadtedAt = creadtedAt;
        this.idPost = idPost;
        this.likes = new ArrayList<>();
    }

    public void addLike(Long id) {
        likes.add(id);
    } 

    public boolean removeLike(Long id) {
        return likes.remove(id);
    }
}
