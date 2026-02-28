package com.istlc.backend.LFGL20260227_usuario.auth.dto;

import java.util.Set;

public class LoginResponse {
    private String accessToken;
    private Set<String> roles;

    public LoginResponse(String accessToken, Set<String> roles) {
        this.accessToken = accessToken;
        this.roles = roles;
    }

    public String getAccessToken() { return accessToken; }
    public Set<String> getRoles() { return roles; }

}