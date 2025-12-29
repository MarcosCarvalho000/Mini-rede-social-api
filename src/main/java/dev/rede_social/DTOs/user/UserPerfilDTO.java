package dev.rede_social.DTOs.user;

public record UserPerfilDTO(Long id, String username, String name, String bio, String avatarUrl, int followersCount, int followingCount, int postsCount) {

}
