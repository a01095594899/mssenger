package com.nhnacademy.login.domain;

public class LoginRequest {
    private final String userId;
    private final String userPassword;

    public LoginRequest(String userId,String userPassword){
        this.userId=userId;
        this.userPassword=userPassword;
    }

    public String getUserId(){return userId;}
    public String getUserPassword(){return userPassword;}
}
