package com.mercato.Mercato.Service;

import com.mercato.Mercato.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    ArrayList<User> userList = new ArrayList<>();

    public List<User> featchAllUsers() {
        // Implementation for retrieving users
        return userList;
    }

    public List<User> addUsers(User user) {
        // Implementation for creating users
        userList.add(user);
        return userList;
    }
}
