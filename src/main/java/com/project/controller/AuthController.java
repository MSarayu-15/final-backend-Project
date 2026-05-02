
package com.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.model.User;
import com.project.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return repo.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
        User u = repo.findByEmail(user.getEmail());
        if(u!=null && u.getPassword().equals(user.getPassword())){
            return "Login Success";
        }
        return "Invalid Credentials";
    }
}
