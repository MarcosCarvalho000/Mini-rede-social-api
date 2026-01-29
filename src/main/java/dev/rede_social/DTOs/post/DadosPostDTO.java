package dev.rede_social.DTOs.post;


import java.util.Date;

import dev.rede_social.DTOs.user.UserDadosDTO;

public record DadosPostDTO(Long id, String content, String visibility, UserDadosDTO author, int likesCount, int commentsCount, Date createdAt) {

}
