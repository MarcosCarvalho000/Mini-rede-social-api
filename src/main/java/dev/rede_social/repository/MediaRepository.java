package dev.rede_social.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.rede_social.models.media.Media;

@Repository
public interface MediaRepository extends JpaRepository<Media, Long> {

}
