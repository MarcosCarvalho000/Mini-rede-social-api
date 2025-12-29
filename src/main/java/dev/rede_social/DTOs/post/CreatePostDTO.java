package dev.rede_social.DTOs.post;

import java.util.List;

public record CreatePostDTO(String content, List<Long> midiaIds, String visibility) {

}
