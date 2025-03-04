package com.crio.coderhack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import com.crio.coderhack.Controller.UserController;
import com.crio.coderhack.Entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserControllerTest {
    
    @Autowired
    private UserController userController;


    @Test
    void testRegisterUser() throws Exception{
        User user = new User();
        user.setUserId("1");
        user.setName("TestUser1");

        User registeredUser = userController.registerUser(user);
        assertNotNull(registeredUser);
        assertEquals(0, registeredUser.getScore());
        assertTrue(registeredUser.getBadges().isEmpty());
    }



}
