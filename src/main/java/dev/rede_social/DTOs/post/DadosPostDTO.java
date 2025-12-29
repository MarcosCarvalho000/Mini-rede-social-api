package dev.rede_social.DTOs.post;


import java.util.Date;
import java.util.List;

import dev.rede_social.DTOs.user.UserDadosDTO;

public record DadosPostDTO(Long id, String content, UserDadosDTO author, List<String> midiaIds, int likesCount, int commentsCount, Date createdAt) {

}
