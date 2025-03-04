package com.crio.coderhack.Repository;

import java.util.Optional;
import com.crio.coderhack.Entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByName(String username);
}
