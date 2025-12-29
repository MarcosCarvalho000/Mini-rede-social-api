package dev.rede_social.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.rede_social.DTOs.ResponseDTO;
import dev.rede_social.DTOs.post.DadosPostDTO;
import dev.rede_social.DTOs.user.UpdateDadosDTO;
import dev.rede_social.DTOs.user.UserDadosDTO;
import dev.rede_social.DTOs.user.UserPerfilDTO;
import dev.rede_social.models.Post.Post;
import dev.rede_social.models.User.Usuario;
import dev.rede_social.models.media.Media;
import dev.rede_social.repository.MediaRepository;
import dev.rede_social.repository.PostRepository;
import dev.rede_social.repository.UsuarioRepository;
import dev.rede_social.security.TokenService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private MediaRepository mediaRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private TokenService tokenService;

    @GetMapping()
    public ResponseDTO getUsers() {
        List<Usuario> list = usuarioRepository.findAll();
        List<UserDadosDTO> res = new ArrayList<>();
        for (Usuario usuario : list) {
            res.add(new UserDadosDTO(usuario.getId(), usuario.getName(), usuario.getNameuser(), usuario.getAvatarUrl()));
        }
        return new ResponseDTO(true, "", res);
    }

    @GetMapping("/me")
    public ResponseDTO getMe(HttpServletRequest request) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario usuario = usuarioRepository.findByEmail(email);

            UserPerfilDTO dados = new UserPerfilDTO(usuario.getId(), usuario.getNameuser(), usuario.getName(), usuario.getBio(), usuario.getAvatarUrl(), usuario.getFollowersCount(), usuario.getFollowingCount(), usuario.getPostsCount());

            return new ResponseDTO(true, "", dados);

        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado", null);
        }        
    }

    @GetMapping("/{id}")
    public ResponseDTO getUser(@PathVariable @NonNull Long id) {
        try {
            Usuario usuario = usuarioRepository.findById(id).get();
            UserPerfilDTO dados = new UserPerfilDTO(usuario.getId(), usuario.getNameuser(), usuario.getName(), usuario.getBio(), usuario.getAvatarUrl(), usuario.getFollowersCount(), usuario.getFollowingCount(), usuario.getPostsCount());
            return new ResponseDTO(true, "", dados);
        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado.", null);
        }
    }

    @PutMapping()
    public ResponseDTO updatePerfil(HttpServletRequest request, @RequestBody UpdateDadosDTO body) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);
    
            user.setName(body.name());
            user.setBio(body.bio());
            user.setAvatarUrl(body.avatarUrl());
            usuarioRepository.save(user);

            return new ResponseDTO(true, "Perfil atualizado com sucesso", new UpdateDadosDTO(user.getName(), user.getBio(), user.getAvatarUrl()));
        } catch (Exception e) {
            return new ResponseDTO(false, "erro ao atualizar dados.", null);
        }
    }

    @DeleteMapping()
    public void deleteUser(HttpServletRequest request) {
        var authHeader = request.getHeader("Authorization");
        authHeader = authHeader.trim();
        String token = authHeader;
        if (authHeader.toLowerCase().startsWith("bearer ")) {
            token = authHeader.substring(7).trim();
        }
        String email = tokenService.validateToken(token);
        Usuario user = usuarioRepository.findByEmail(email);

        List<Long> followers = user.getFollowers();
        for (Long id : followers) {
            try {
                Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(id)).get();
                usuario.delFollowing(user.getId());
            } catch (Exception e) {
                continue;
            }
        }
        List<Long> following = user.getFollowing();
        for (Long id : following) {
            try {
                Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(id)).get();
                usuario.delFollower(user.getId());
            } catch (Exception e) {
                continue;
            }
        }

        usuarioRepository.delete(Objects.requireNonNull(user));
    }

    @GetMapping("/{id}/followers")
    public ResponseDTO getFollowers(@PathVariable @NonNull Long id) {
        try {
            Usuario user = usuarioRepository.findById(id).get();
            List<Long> list = user.getFollowers();
            List<UserDadosDTO> arr = new ArrayList<>();
            
            for (Long i : list) {
                try {
                    Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(i)).get();
                    arr.add(new UserDadosDTO(usuario.getId(), usuario.getName(), usuario.getUsername(), usuario.getAvatarUrl()));
                } catch (Exception e) {
                    continue;
                }
                
            }

            return new ResponseDTO(true, "ok", arr);
        } catch (Exception e) {
            return new ResponseDTO(false, "algo de errado ao buscar usuario/s.", null);
        }
    }

    @GetMapping("/{id}/following")
    public ResponseDTO getFollowing(@PathVariable @NonNull Long id) {
        try {
            Usuario user = usuarioRepository.findById(id).get();
            List<Long> list = user.getFollowing();
            List<UserDadosDTO> arr = new ArrayList<>();
            for (Long i : list) {
                try {
                    Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(i)).get();
                    arr.add(new UserDadosDTO(usuario.getId(), usuario.getName(), usuario.getUsername(), usuario.getAvatarUrl()));
                } catch (Exception e) {
                    continue;
                }
            }

            return new ResponseDTO(true, "ok", arr);
        } catch (Exception e) {
            return new ResponseDTO(false, "algo de errado ao buscar usuario/s.", null);
        }
    }

    @PostMapping("/{id}/follow")
    public ResponseDTO follow(HttpServletRequest request ,@PathVariable @NonNull Long id) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Usuario userParaSeguir = usuarioRepository.findById(id).get();
            List<Long> listFollowers = userParaSeguir.getFollowers();
            for (Long i : listFollowers) {
                if (i.equals(user.getId())) {
                    return new ResponseDTO(false, "você já é um seguidor desse usuario.", null);
                }
            }

            userParaSeguir.addFollower(user.getId());
            user.addFollowing(userParaSeguir.getId());

            usuarioRepository.save(user);
            usuarioRepository.save(userParaSeguir);

            return new ResponseDTO(true, "ok", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado.", null);
        }
    }

    @DeleteMapping("/{id}/unfollow")
    public ResponseDTO unfollow(HttpServletRequest request, @PathVariable @NonNull Long id) {
        try {
            var authHeader = request.getHeader("Authorization");
            authHeader = authHeader.trim();
            String token = authHeader;
            if (authHeader.toLowerCase().startsWith("bearer ")) {
                token = authHeader.substring(7).trim();
            }
            String email = tokenService.validateToken(token);
            Usuario user = usuarioRepository.findByEmail(email);

            Usuario user2 = usuarioRepository.findById(id).get();
            List<Long> listFollowers = user2.getFollowers();
            for (Long i : listFollowers) {
                if (i.equals(user.getId())) {
                    user2.delFollower(user.getId());
                    user.delFollowing(id);

                    usuarioRepository.save(user);
                    usuarioRepository.save(user2);
                    return new ResponseDTO(true, "ok", null);
                }
            }
            return new ResponseDTO(false, "você não segue esse usuario.", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado.", null);
        }
    }

    @GetMapping("/{id}/posts/{offset}/{limit}")
    public ResponseDTO getPosts(@PathVariable Long id, @PathVariable int offset, @PathVariable int limit) {
        try {
            Usuario user = usuarioRepository.findById(Objects.requireNonNull(id)).get();

            List<DadosPostDTO> posts = new ArrayList<>();
            int i = 0;
            for (Long idpost : user.getPosts()) {
                i++;
                if (i >= offset) {
                    Post post = postRepository.findById(Objects.requireNonNull(idpost)).get();
                    UserDadosDTO author = new UserDadosDTO(user.getId(), user.getName(),user.getNameuser(), user.getAvatarUrl());
                    List<String> medias = new ArrayList<>();
                    for (Long idMedia : post.getMidiaIds()) {
                        try {
                            Media media = mediaRepository.findById(Objects.requireNonNull(idMedia)).get();
                            medias.add(media.getUuid());
                        } catch (Exception e) {
                            // TODO: handle exception
                        }
                        
                    }
                    DadosPostDTO dados = new DadosPostDTO(post.getId(),post.getContent(),author,medias, post.getLikes().size(), post.getComments().size(), post.getCreatedAt());
                    posts.add(dados);
                }
                if (posts.size() >= limit) break;
            }

            return new ResponseDTO(true, "", posts);
        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado.", null);
        }
    }

}
