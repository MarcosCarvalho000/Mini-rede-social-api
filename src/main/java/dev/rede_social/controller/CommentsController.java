package dev.rede_social.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.rede_social.DTOs.ResponseDTO;
import dev.rede_social.DTOs.comment.UpdateCommentDTO;
import dev.rede_social.services.CommentsService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/comments")
public class CommentsController {

    @Autowired
    private CommentsService commentsService;

    @PutMapping("/{id}")
    public ResponseDTO updateComments(HttpServletRequest request, @PathVariable Long id, @RequestBody UpdateCommentDTO body) {
        return commentsService.updateComments(request, id, body);
    }

    @DeleteMapping("/{id}")
    public ResponseDTO deleteComments(HttpServletRequest request ,@PathVariable Long id) {
        return commentsService.deleteComments(request, id);
    }

    @PostMapping("/{id}/like")
    public ResponseDTO like(HttpServletRequest request, @PathVariable Long id) {
        return commentsService.like(request, id);
    }

    @DeleteMapping("/{id}/unlike")
    public ResponseDTO unlike(HttpServletRequest request, @PathVariable Long id) {
        return commentsService.unlike(request, id);
    }
}
