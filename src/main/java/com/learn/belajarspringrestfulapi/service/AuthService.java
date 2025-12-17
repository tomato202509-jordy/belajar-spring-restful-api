package com.learn.belajarspringrestfulapi.service;

import com.learn.belajarspringrestfulapi.entity.User;
import com.learn.belajarspringrestfulapi.model.LoginUserRequest;
import com.learn.belajarspringrestfulapi.model.TokenResponse;
import com.learn.belajarspringrestfulapi.repository.UserRepository;
import com.learn.belajarspringrestfulapi.security.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ValidationService validationService;

    @Transactional
    public TokenResponse login(LoginUserRequest request) {
        validationService.validate(request);

        User user = userRepository.findById(request.getUsername())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong"));

        if(BCrypt.checkpw(request.getPassword(), user.getPassword())) {
            user.setToken(UUID.randomUUID().toString());
            user.setTokenExpiresAt(next30Days());
            userRepository.save(user);

            return TokenResponse.builder()
                    .token(user.getToken())
                    .expiredAt(user.getTokenExpiresAt())
                    .build();
        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password wrong");
        }
    }
    @Transactional
    public void logout(User user) {
        user.setToken(null);
        user.setTokenExpiresAt(null);

        userRepository.save(user);
    }

    private Long next30Days() {
        return System.currentTimeMillis() * (1000*16*24*30);
    }
}
