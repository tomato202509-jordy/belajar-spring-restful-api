package com.learn.belajarspringrestfulapi.controller;

import com.learn.belajarspringrestfulapi.entity.User;
import com.learn.belajarspringrestfulapi.model.LoginUserRequest;
import com.learn.belajarspringrestfulapi.model.TokenResponse;
import com.learn.belajarspringrestfulapi.model.WebResponse;
import com.learn.belajarspringrestfulapi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.json.JsonMapper;

@RestController
public class AuthController {
    @Autowired
    private AuthService authService;
    @Autowired
    private JsonMapper.Builder builder;

    @PostMapping(
            path = "/api/auth/login",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<TokenResponse> login(@RequestBody LoginUserRequest request) {
      TokenResponse tokenResponse=  authService.login(request);
      return WebResponse.<TokenResponse>builder().data(tokenResponse).build();
    }

    @DeleteMapping(
            path="/api/auth/logout",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<String> logout(User user) {
        authService.logout(user);
        return WebResponse.<String>builder().data("Ok").build();
    }
}
