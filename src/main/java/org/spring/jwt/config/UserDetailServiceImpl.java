package org.spring.jwt.config;

import org.spring.jwt.entity.UserInfo;
import org.spring.jwt.repository.JwtRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Component
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    private JwtRepository jwtRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserInfo> userInfo = jwtRepository.findByUsername(username);
        return jwtRepository.findByUsername(username).map(UserDetailsImpl:: new)
                .orElseThrow(()->  new UsernameNotFoundException("UserNotFound by Username " +username));
    }
}
