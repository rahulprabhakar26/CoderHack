package com.crio.coderhack.Repository;

import java.util.List;
import java.util.Optional;
import com.crio.coderhack.Entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository 
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByName(String username);

     // Fetch all users sorted by score in descending order
     List<User> findAllByOrderByScoreDesc();
}

// @Query(value = "{}", sort = "{score: -1}")
// List<User> findAllSortedByScore();
//}
