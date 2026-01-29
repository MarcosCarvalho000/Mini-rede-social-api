package dev.rede_social.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import dev.rede_social.DTOs.ResponseDTO;
import dev.rede_social.DTOs.post.DadosPostDTO;
import dev.rede_social.DTOs.user.UpdateDadosDTO;
import dev.rede_social.DTOs.user.UserDadosDTO;
import dev.rede_social.DTOs.user.UserPerfilDTO;
import dev.rede_social.models.Post.Post;
import dev.rede_social.models.User.Usuario;
import dev.rede_social.models.followers.Followers;
import dev.rede_social.models.following.Following;
import dev.rede_social.repository.FollowersRepository;
import dev.rede_social.repository.FollowingRepository;
import dev.rede_social.repository.PostRepository;
import dev.rede_social.repository.UsuarioRepository;
import dev.rede_social.security.TokenService;
import jakarta.servlet.http.HttpServletRequest;

@Service
public class UsersService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private FollowersRepository followersRepository;

    @Autowired
    private FollowingRepository followingRepository;

    public ResponseDTO getUsers() {
        List<Usuario> list = usuarioRepository.findAll();
        List<UserDadosDTO> res = new ArrayList<>();
        for (Usuario usuario : list) {
            res.add(new UserDadosDTO(usuario.getId(), usuario.getName(), usuario.getNameuser(), usuario.getAvatarUrl()));
        }
        return new ResponseDTO(true, "", res);
    }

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

            UserPerfilDTO dados = new UserPerfilDTO(usuario.getId(), usuario.getNameuser(), usuario.getName(), usuario.getBio(), usuario.getAvatarUrl(), usuario.getFollowers().size(), usuario.getFollowing().size(), usuario.getPosts().size());

            return new ResponseDTO(true, "", dados);

        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado", null);
        } 
    }

    public ResponseDTO getUser(@PathVariable @NonNull Long id) {
        try {
            Usuario usuario = usuarioRepository.findById(id).get();
            int followersCount = buscaFollowers(usuario).size();
            int followingCount = buscaFollowing(usuario).size();

            UserPerfilDTO dados = new UserPerfilDTO(usuario.getId(), usuario.getNameuser(), usuario.getName(), usuario.getBio(), usuario.getAvatarUrl(), followersCount, followingCount, usuario.getPosts().size());
            return new ResponseDTO(true, "", dados);
        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado.", null);
        }
    }

    public List<Followers> buscaFollowers(Usuario usuario) {
        List<Followers> newList = new ArrayList<>();
        for (Followers follower : usuario.getFollowers()) {
            try {
                usuarioRepository.findById(Objects.requireNonNull(follower.getUserFollower())).get();
                newList.add(follower);
            } catch (Exception e) {
                continue;
            }
            
        }
        return newList;
    }

    public List<Following> buscaFollowing(Usuario usuario) {
        List<Following> newList = new ArrayList<>();
        for (Following following : usuario.getFollowing()) {
            try {
                usuarioRepository.findById(Objects.requireNonNull(following.getUserFollowing())).get();
                newList.add(following);
            } catch (Exception e) {
                continue;
            }
            
        }
        return newList;
    }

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

    public void deleteUser(HttpServletRequest request) {
        var authHeader = request.getHeader("Authorization");
        authHeader = authHeader.trim();
        String token = authHeader;
        if (authHeader.toLowerCase().startsWith("bearer ")) {
            token = authHeader.substring(7).trim();
        }
        String email = tokenService.validateToken(token);
        Usuario user = usuarioRepository.findByEmail(email);

        for (Followers followers : user.getFollowers()) {
            try {
                followersRepository.deleteById(Objects.requireNonNull(followers.getId()));
            } catch (Exception e) {
                continue;
            }
        }
        for (Following following : user.getFollowing()) {
            try {
                followingRepository.deleteById(Objects.requireNonNull(following.getId()));
            } catch (Exception e) {
                continue;
            }
        }

        usuarioRepository.delete(Objects.requireNonNull(user));
    }

    public ResponseDTO getFollowers(@PathVariable @NonNull Long id) {
        try {
            Usuario user = usuarioRepository.findById(id).get();
            List<UserDadosDTO> arr = new ArrayList<>();
            
            for (Followers followers : user.getFollowers()) {
                try {
                    Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(followers.getUserFollower())).get();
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

    public ResponseDTO getFollowing(@PathVariable @NonNull Long id) {
        try {
            Usuario user = usuarioRepository.findById(id).get();

            List<UserDadosDTO> arr = new ArrayList<>();
            for (Following following : user.getFollowing()) {
                try {
                    Usuario usuario = usuarioRepository.findById(Objects.requireNonNull(following.getUserFollowing())).get();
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
            for (Followers followers: userParaSeguir.getFollowers()) {

                if (followers.getUserFollower().equals(user.getId())) {
                    return new ResponseDTO(false, "você já é um seguidor desse usuario.", null);
                }
            }

            followersRepository.save(new Followers(userParaSeguir, user.getId()));
            followingRepository.save(new Following(user, userParaSeguir.getId()));

            return new ResponseDTO(true, "ok", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado.", null);
        }
    }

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

            for (Followers followers : user2.getFollowers()) {
                if (followers.getUserFollower().equals(user.getId())) {
                    followersRepository.deleteById(Objects.requireNonNull(followers.getId()));

                    for (Following following : user.getFollowing()) {
                     if (following.getUser().getId().equals(user.getId())) {
                        followingRepository.deleteById(Objects.requireNonNull(following.getId()));
                     }
                        
                    }
                    followingRepository.deleteById(Objects.requireNonNull(user.getId()));

                    return new ResponseDTO(true, "ok", null);
                }
            }
            return new ResponseDTO(false, "você não segue esse usuario.", null);
        } catch (Exception e) {
            return new ResponseDTO(false, "usuario não encontrado.", null);
        }
    }

    public ResponseDTO getPosts(@PathVariable Long id, @PathVariable int offset, @PathVariable int limit) {
        try {
            Usuario user = usuarioRepository.findById(Objects.requireNonNull(id)).get();

            List<DadosPostDTO> posts = new ArrayList<>();
            int i = 0;
            for (Post post : user.getPosts()) {
                i++;
                if (i >= offset) {
                    UserDadosDTO author = new UserDadosDTO(user.getId(), user.getName(),user.getNameuser(), user.getAvatarUrl());
                    
                    DadosPostDTO dados = new DadosPostDTO(post.getId(),post.getContent(),post.getVisibility(),author, post.getLikes().size(), post.getComments().size(), post.getCreatedAt());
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
