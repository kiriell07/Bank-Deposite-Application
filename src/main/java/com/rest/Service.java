package com.rest;

import com.user.User;

public class Service {
    public User creatingUser(String name, double balance){
        return new User(name, balance);
    }
}
