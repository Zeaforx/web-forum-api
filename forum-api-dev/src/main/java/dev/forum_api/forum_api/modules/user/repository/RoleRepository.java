package dev.forum_api.forum_api.modules.user.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import dev.forum_api.forum_api.modules.user.models.ERole;
import dev.forum_api.forum_api.modules.user.models.Role;

public interface RoleRepository extends MongoRepository<Role, String> {
    Optional<Role> findByName(ERole name);

}
