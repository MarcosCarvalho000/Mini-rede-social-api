package dev.rede_social.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.rede_social.DTOs.ResponseDTO;
import dev.rede_social.DTOs.comment.CreateCommentDTO;
import dev.rede_social.DTOs.comment.DadosCommentsDTO;
import dev.rede_social.DTOs.post.CreatePostDTO;
import dev.rede_social.DTOs.post.DadosPostDTO;
import dev.rede_social.DTOs.post.UpdatePostDTO;
import dev.rede_social.DTOs.user.UserDadosDTO;
import dev.rede_social.models.Comment.Comment;
import dev.rede_social.models.Post.Post;
import dev.rede_social.models.User.Usuario;
import dev.rede_social.models.media.Media;
import dev.rede_social.repository.CommentRepository;
import dev.rede_social.repository.MediaRepository;
import dev.rede_social.repository.PostRepository;
import dev.rede_social.repository.UsuarioRepository;
import dev.rede_social.security.TokenService;
import jakarta.servlet.http.HttpServletRequest;

@Service
public class PostsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private MediaRepository mediaRepository;

    public ResponseDTO createPost(HttpServletRequest request, CreatePostDTO body) {

        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);
            
            Post post = new Post(body.content(), body.visibility(), user.getId(), body.midiaIds(), new Date());

            postRepository.save(post);
            user.addPost(post.getId());
            usuarioRepository.save(user);

            return new ResponseDTO(true, "post criado com sucesso.", post);
        } catch (Exception e) {
            return new ResponseDTO(false, "erro para criar post", null);
        }
    }

    public ResponseDTO getPost(Long id) {
        try {
            Post post = postRepository.findById(Objects.requireNonNull(id)).get();
            Usuario user = usuarioRepository.findById(Objects.requireNonNull(post.getAuthor())).get();

            UserDadosDTO author = new UserDadosDTO(user.getId(), user.getName(), user.getNameuser(), user.getAvatarUrl());
            List<String> medias = new ArrayList<>();
            for (Long idMedia : post.getMidiaIds()) {
                try {
                    Media media = mediaRepository.findById(Objects.requireNonNull(idMedia)).get();
                    medias.add(media.getUuid());
                } catch (Exception e) {
                    // TODO: handle exception
                }
                
            }
            return new ResponseDTO(true, "", new DadosPostDTO(post.getId(),post.getContent(),author,medias,post.getLikes().size() , post.getComments().size(), post.getCreatedAt()));
        } catch (Exception e) {
            return new ResponseDTO(false, "esse post não existe", null);
        }
    }

    public ResponseDTO updatePost(HttpServletRequest request, Long id ,UpdatePostDTO body) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Post post = postRepository.findById(Objects.requireNonNull(id)).get();
            if (post.getAuthor() == user.getId()) {
                post.setContent(body.content());
                post.setVisibility(body.visibility());
                postRepository.save(post);
                return new ResponseDTO(true, "", post);
            } else {
                return new ResponseDTO(false, "esse post não é seu.", null);
            }

        } catch (Exception e) {
            return new ResponseDTO(false, "post não encontrado.", null);
        }
    }

    public ResponseDTO deletePost(HttpServletRequest request, Long id) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Post post = postRepository.findById(Objects.requireNonNull(id)).get();
            if (post.getAuthor() == user.getId()) {
                user.delPost(id);
                postRepository.delete(post);
                return new ResponseDTO(true, "ok", null);
            } else return new ResponseDTO(false, "esse post não é seu", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "esse post não existe.", null);
        }
    }

    public ResponseDTO createComments(HttpServletRequest request ,Long id, CreateCommentDTO body) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Post post = postRepository.findById(Objects.requireNonNull(id)).get();
            Comment comment = new Comment(body.content(), user.getId(), new Date(), post.getId());
            commentRepository.save(comment);
            post.addComment(comment.getId());
            postRepository.save(post);

            return new ResponseDTO(true, "", comment);
        } catch (Exception e) {
            return new ResponseDTO(false, "post não encontrado.", null);
        }
    }

    public ResponseDTO getComments(Long id) {
        try {
            Post post = postRepository.findById(Objects.requireNonNull(id)).get();
            List<DadosCommentsDTO> list = new ArrayList<>();
            
            for (Long idComments : post.getComments()) {
                Comment comment = commentRepository.findById(Objects.requireNonNull(idComments)).get();
                Usuario user = usuarioRepository.findById(Objects.requireNonNull(comment.getAuthor())).get();

                UserDadosDTO author = new UserDadosDTO(user.getId(),user.getName(),user.getNameuser(),user.getAvatarUrl());

                DadosCommentsDTO dados = new DadosCommentsDTO(comment.getId(), comment.getContent(), author, comment.getCreadtedAt(), comment.getLikes().size());
                list.add(dados);
            }

            return new ResponseDTO(true, "", list);
        } catch (Exception e) {
            return new ResponseDTO(false, "post não encontrado.", null);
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

            Post post = postRepository.findById(Objects.requireNonNull(id)).get();
            for (Long idUser : post.getLikes()) {
                if (idUser.equals(user.getId())) {
                    post.removeLike(user.getId());
                    postRepository.save(post);
                    return new ResponseDTO(true, "ok", false);
                }
            }
            post.addLike(user.getId());
            postRepository.save(post);
            return new ResponseDTO(true, "ok", true);
        } catch (Exception e) {
            return new ResponseDTO(false, "post não encontrado.", null);
        }
    }

    public ResponseDTO verificarLike(HttpServletRequest request, Long id) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Post post = postRepository.findById(Objects.requireNonNull(id)).get();
            for (Long idUser : post.getLikes()) {
                if (idUser.equals(user.getId())) {
                    return new ResponseDTO(true, "ok", true);
                }
            }
            return new ResponseDTO(false, "você não deu like ainda.", false);
        } catch (Exception e) {
            return new ResponseDTO(false, "post não encontrado.", null);
        }
    }
}
