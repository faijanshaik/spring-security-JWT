package org.spring.jwt.service;

import org.spring.jwt.dto.AuthRequest;
import org.spring.jwt.entity.UserInfo;
import org.spring.jwt.repository.JwtRepository;
import org.spring.jwt.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private JwtRepository jwtRepository;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);


    public String verify(AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
        if(authentication.isAuthenticated()) {
           // return "Successfully authenticated";
            return jwtUtil.generateToken(authRequest);
        }else{
            return "please check username or password";
        }
    }

    public void regiser(UserInfo user) {
        user.setPassword(encoder.encode(user.getPassword()));
        jwtRepository.save(user);
    }
}
