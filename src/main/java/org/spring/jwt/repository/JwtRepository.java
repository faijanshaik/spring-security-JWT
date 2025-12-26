package org.spring.jwt.repository;

import org.spring.jwt.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JwtRepository extends JpaRepository<UserInfo, Integer> {

    public Optional<UserInfo> findByUsername(String username);
}
