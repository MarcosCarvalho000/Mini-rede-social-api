package dev.rede_social.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.rede_social.models.followers.Followers;

@Repository
public interface FollowersRepository extends JpaRepository<Followers, Long> {

}
