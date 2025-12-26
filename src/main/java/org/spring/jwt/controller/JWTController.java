package org.spring.jwt.controller;

import org.spring.jwt.dto.AuthRequest;
import org.spring.jwt.entity.UserInfo;
import org.spring.jwt.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class JWTController {

    @Autowired
    UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody UserInfo user){
        userService.regiser(user);
        return "registered";
    }
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request){
        String string = userService.verify(request);
        return string;
    }
}
