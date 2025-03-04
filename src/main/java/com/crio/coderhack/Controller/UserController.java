package com.crio.coderhack.Controller;

import java.util.List;
import com.crio.coderhack.Entity.User;
import com.crio.coderhack.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // @GetMapping("/{userId}")
    // public User getUserById(@PathVariable String userId) {
    //     return userService.getUserById(userId);
    // }
    @GetMapping("/{userId}")
public ResponseEntity<User> getUserById(@PathVariable String userId) {
    User user = userService.getUserById(userId);
    return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
}


    @PostMapping
    public User registerUser(@Validated @RequestBody User user) throws Exception  {
        return userService.registerUser(user);
    }

//     @PostMapping
// public ResponseEntity<User> registerUser(@Validated @RequestBody User user) throws Exception {
//     User createdUser = userService.registerUser(user);
//     return ResponseEntity.status(201).body(createdUser);
// }


    @PutMapping("/{userId}")
    public User updateUserScore(@PathVariable String userId, @RequestParam int score){
        return userService.updateUserScore(userId, score);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}


