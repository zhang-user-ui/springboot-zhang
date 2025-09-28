package org.example.springmvcexamples.service;

import org.example.springmvcexamples.dox.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private static List<User> USERS = create();

    private static List<User> create(){
        User u = User.builder()
                .id("1")
                .name("z")
                .account("admin")
                .role(User.ADMIN)
                .password("$2a$10$SFeZc283MxqoyESfpHxFmuPNEVNtohLwCqgP8C97U0ExDAdDYn5Cq")
                .build();
        return List.of(u);
    }

    public List<User> listUser(){
        return USERS;
    }


    public User getUserByAccount(String account){
        return USERS.stream()
                .filter(u -> u.getAccount().equals(account))
                .findFirst()
                .orElse(null);
    }
}
