package com.example.signin_project;



import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired 
    private UserRepository userRepository; 

    @PostMapping("/signin")
    public String handleSignIn(@RequestBody User user) {
        userRepository.save(user); 

        System.out.println("Saved user to database with email: " + user.getEmail());
        return "{\"message\": \"User signed up successfully!\"}"; 
    }
}