package dev.rede_social.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.rede_social.models.Comment.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long>{

}
