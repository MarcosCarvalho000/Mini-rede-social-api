package dev.rede_social.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.rede_social.DTOs.ResponseDTO;
import dev.rede_social.DTOs.user.UpdateDadosDTO;
import dev.rede_social.services.UsersService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/users")
public class UsersController {


    @Autowired
    private UsersService usersService;

    @GetMapping()
    public ResponseDTO getUsers() {
        return usersService.getUsers();
    }

    @GetMapping("/me")
    public ResponseDTO getMe(HttpServletRequest request) {
           return usersService.getMe(request);
    }

    @GetMapping("/{id}")
    public ResponseDTO getUser(@PathVariable @NonNull Long id) {
        return usersService.getUser(id);
    }

    @PutMapping()
    public ResponseDTO updatePerfil(HttpServletRequest request, @RequestBody UpdateDadosDTO body) {
        return usersService.updatePerfil(request, body);
    }

    @DeleteMapping()
    public void deleteUser(HttpServletRequest request) {
        usersService.deleteUser(request);
    }

    @GetMapping("/{id}/followers")
    public ResponseDTO getFollowers(@PathVariable @NonNull Long id) {
        return usersService.getFollowers(id);
    }

    @GetMapping("/{id}/following")
    public ResponseDTO getFollowing(@PathVariable @NonNull Long id) {
        return usersService.getFollowing(id);
    }

    @PostMapping("/{id}/follow")
    public ResponseDTO follow(HttpServletRequest request ,@PathVariable @NonNull Long id) {
        return usersService.follow(request, id);
    }

    @DeleteMapping("/{id}/unfollow")
    public ResponseDTO unfollow(HttpServletRequest request, @PathVariable @NonNull Long id) {
        return usersService.unfollow(request, id);
    }

    @GetMapping("/{id}/posts")
    public ResponseDTO getPosts(@PathVariable Long id, @RequestParam(defaultValue = "0") int offset, @RequestParam(defaultValue = "10") int limit) {
        return usersService.getPosts(id, offset, limit);
    }

}
