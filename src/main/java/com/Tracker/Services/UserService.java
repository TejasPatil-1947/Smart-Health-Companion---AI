package com.Tracker.Services;

import com.Tracker.Entity.User;
import com.Tracker.Entity.Vital;
import com.Tracker.dtos.UpdatePassword;
import com.Tracker.dtos.UserDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUser();

    UserDto getUserById(Long userId);

    UserDto getUserByEmail(String email);

    UserDto updateProfile(Long userId, UserDto updateUser);

    void updateProfileImage(Long userId, MultipartFile file);

    void updatePhoneNumber(Long userId, Long phoneNumber);

    void changePassword(Long userId, UpdatePassword updatePassword);

    void deleteUser(Long userId);

    String buildPrompt(Long userId);

}
