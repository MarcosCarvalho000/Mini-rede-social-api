package dev.rede_social.services;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.rede_social.DTOs.ResponseDTO;
import dev.rede_social.DTOs.comment.UpdateCommentDTO;
import dev.rede_social.models.Comment.Comment;
import dev.rede_social.models.Post.Post;
import dev.rede_social.models.User.Usuario;
import dev.rede_social.repository.CommentRepository;
import dev.rede_social.repository.PostRepository;
import dev.rede_social.repository.UsuarioRepository;
import dev.rede_social.security.TokenService;
import jakarta.servlet.http.HttpServletRequest;

@Service
public class CommentsService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private TokenService tokenService;

    public ResponseDTO updateComments(HttpServletRequest request, Long id, UpdateCommentDTO body) {

        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Comment comment = commentRepository.findById(Objects.requireNonNull(id)).get();
            if (user.getId() == comment.getAuthor()) {

                comment.setContent(body.content());
                commentRepository.save(comment);
                return new ResponseDTO(true, "", comment);
            } else return new ResponseDTO(false, "", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "comment não encontrado.", null);
        }
    }

    public ResponseDTO deleteComments(HttpServletRequest request, Long id) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Comment comment = commentRepository.findById(Objects.requireNonNull(id)).get();
            if (comment.getAuthor() == user.getId()) {
                Post post = postRepository.findById(Objects.requireNonNull(comment.getIdPost())).get();
                post.removeComment(id);
                postRepository.save(post);
                commentRepository.delete(comment);
                return new ResponseDTO(true, "ok", null);
            } else return new ResponseDTO(false, "esse comment não é seu.", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "comment não encontrado.", null);
        }
    }

    public ResponseDTO like(HttpServletRequest request, Long id) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Comment comment = commentRepository.findById(Objects.requireNonNull(id)).get();
            for (Long idUser : comment.getLikes()) {
                if (idUser.equals(user.getId())) return new ResponseDTO(false, "você ja deu like", null);
            }
            comment.addLike(user.getId());
            commentRepository.save(comment);
            return new ResponseDTO(true, "ok", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "comment não encontrado.", null);
        }
    }

    public ResponseDTO unlike(HttpServletRequest request, Long id) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Comment comment = commentRepository.findById(Objects.requireNonNull(id)).get();
            for (Long idUser : comment.getLikes()) {
                if (idUser.equals(user.getId())) {
                    comment.removeLike(user.getId());
                    commentRepository.save(comment);
                    return new ResponseDTO(true, "ok", null);
                }
            }
            return new ResponseDTO(false, "você não deu like ainda.", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "comment não encontrado.", null);
        }
    }
}
