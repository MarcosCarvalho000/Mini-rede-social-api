package dev.rede_social.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.rede_social.models.following.Following;

@Repository
public interface FollowingRepository extends JpaRepository<Following, Long> {

}
