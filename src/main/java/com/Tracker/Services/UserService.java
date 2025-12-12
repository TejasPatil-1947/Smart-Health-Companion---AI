package com.Tracker.Services;

import com.Tracker.Entity.User;

import java.util.List;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUser();
}
