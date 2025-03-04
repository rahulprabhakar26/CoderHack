package com.crio.coderhack.Service;

import java.util.Comparator;
import java.util.*;
import com.crio.coderhack.Entity.User;
import com.crio.coderhack.Repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        users.sort(Comparator.comparingInt(User::getScore).reversed()); // O(nlogn)
        return users;
    }

    public User getUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found."));
    }
    
    public User registerUser(User user) throws Exception{

        Optional<User> byUserName = userRepository.findByName(user.getName());

        if(byUserName.isPresent()){
            throw new Exception("User with name "+user.getName()+" already exist.");
        }
        user.setScore(0);
        user.setBadges(new ArrayList<>());
        return userRepository.save(user);
    }

    public User updateUserScore(String userId, int score){
        User user = getUserById(userId);

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }

        user.setScore(score);

        // Assign badges based on score
        List<String> badges = new ArrayList<>();
        if (score >= 1) badges.add("Code Ninja");
        if (score >= 30) badges.add("Code Champ");
        if (score >= 60) badges.add("Code Master");

        user.setBadges(badges);
        return userRepository.save(user);
    }

    public void deleteUser(String userId) {
        userRepository.deleteById(userId);
    }
    
}
