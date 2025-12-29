package dev.rede_social.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.rede_social.DTOs.ResponseDTO;
import dev.rede_social.DTOs.comment.CreateCommentDTO;
import dev.rede_social.DTOs.post.CreatePostDTO;
import dev.rede_social.DTOs.post.UpdatePostDTO;
import dev.rede_social.services.PostsService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/posts")
public class PostsController {

    @Autowired
    private PostsService postsService;


    @PostMapping()
    public ResponseDTO Create(HttpServletRequest request, @RequestBody CreatePostDTO body) {

        return postsService.createPost(request, body);
    }

    @GetMapping("/{id}")
    public ResponseDTO getPost(@PathVariable Long id) {
        return postsService.getPost(id);
    }

    @PutMapping("/{id}")
    public ResponseDTO updatePost(HttpServletRequest request, @PathVariable Long id, @RequestBody UpdatePostDTO body) {
        return postsService.updatePost(request, id, body);
    }

    @DeleteMapping("/{id}")
    public ResponseDTO deletePost(HttpServletRequest request, @PathVariable Long id) {
        return postsService.deletePost(request, id);
    }

    @PostMapping("/{id}/comments")
    public ResponseDTO createComments(HttpServletRequest request ,@PathVariable Long id, @RequestBody CreateCommentDTO body) {
        return postsService.createComments(request ,id, body);
    }

    @GetMapping("/{id}/comments")
    public ResponseDTO getComments(@PathVariable Long id) {
        return postsService.getComments(id);
    }

    @PostMapping("/{id}/like")
    public ResponseDTO like(HttpServletRequest request, @PathVariable Long id) {
        return postsService.like(request, id);
    }

    @GetMapping("/{id}/verificarlike")
    public ResponseDTO verificarlike(HttpServletRequest request, @PathVariable Long id) {
        return postsService.verificarLike(request, id);
    }

}
