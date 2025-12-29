package dev.rede_social.DTOs.comment;

import java.util.Date;

import dev.rede_social.DTOs.user.UserDadosDTO;

public record DadosCommentsDTO(Long id, String content, UserDadosDTO author, Date createdAt, int likes) {

}
