package com.Tracker.Services;

import com.Tracker.Entity.User;
import com.Tracker.dtos.UserDto;

import java.util.List;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUser();

    UserDto getUserById(Long userId);

    UserDto getUserByEmail(String email);

    UserDto updateProfile(Long userId, UserDto updateUser);

    void updateProfileImage(Long userId, String imageUrl);

    void updatePhoneNumber(Long userId, Long phoneNumber);

    void changePassword(Long userId,String oldPassword, String newPassword);

    void deleteUser(Long userId);

}
