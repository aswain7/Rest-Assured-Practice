package com.api.RequestModel;

public class LoginRequest {
    private String username;
    private String password;
    private String expiresInMins;
    public LoginRequest(String password, String expiresInMins, String username) {
        this.password = password;
        this.expiresInMins = expiresInMins;
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getExpiresInMins() {
        return expiresInMins;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
       this.password = password;
    }

    public void setExpiresInMins(String expiresInMins) {
        this.expiresInMins = expiresInMins;
    }

    @Override
    public String toString() {
        return "LoginRequest{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", expiresInMins='" + expiresInMins + '\'' +
                '}';
    }
}
