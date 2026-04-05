package com.example.main.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.main.model.User;

@Service
public class UserService {

    public List<User> getUsers() {

        List<User> users = new ArrayList<>();

        users.add(new User(1, "田中"));
        users.add(new User(2, "佐藤"));

        return users;
    }
}
