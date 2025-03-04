package com.crio.coderhack.Controller;

import java.util.List;
import java.util.Map;
import com.crio.coderhack.Entity.User;
import com.crio.coderhack.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coderhack/api/v1")
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // @GetMapping("/{userId}")
    // public User getUserById(@PathVariable String userId) {
    //     return userService.getUserById(userId);
    // }
    @GetMapping("/users/{userId}")
public ResponseEntity<User> getUserById(@PathVariable String userId) {
    User user = userService.getUserById(userId);
    return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
}


    @PostMapping("/users")
    public User registerUser(@Validated @RequestBody User user) throws Exception  {
        return userService.registerUser(user);
    }

//     @PostMapping
// public ResponseEntity<User> registerUser(@Validated @RequestBody User user) throws Exception {
//     User createdUser = userService.registerUser(user);
//     return ResponseEntity.status(201).body(createdUser);
// }



//     @PutMapping("/users/{userId}")
// public ResponseEntity<User> updateUserScore(@PathVariable String userId, @RequestParam int score) {
//     User updatedUser = userService.updateUserScore(userId, score);
//     return updatedUser != null ? ResponseEntity.ok(updatedUser) : ResponseEntity.notFound().build();
// }

@PutMapping("/users/{userId}")
public ResponseEntity<User> updateUserScore(@PathVariable String userId, @RequestBody Map<String, Integer> requestBody) {
    if (!requestBody.containsKey("score")) {
        return ResponseEntity.badRequest().build();
    }
    
    int  score = requestBody.get("score");
    User updatedUser = userService.updateUserScore(userId, score);
    return ResponseEntity.ok(updatedUser);
}





    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}


