package com.Tracker.Services.Impl;

import com.Tracker.Entity.Role;
import com.Tracker.Entity.User;
import com.Tracker.Exception.EmailNotFoundException;
import com.Tracker.Exception.InvalidPasswordException;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.UserService;
import com.Tracker.dtos.UserDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ModelMapper modelMapper;


    public User userDtoToUser(UserDto userDto){
        return modelMapper.map(userDto,User.class);
    }

    public UserDto userToUserDto(User user){
        return modelMapper.map(user,UserDto.class);
    }

    @Override
    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public UserDto getUserById(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("No user found with id: " + userId));
        return userToUserDto(user);
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new EmailNotFoundException("User not found with email id " + email));
        return userToUserDto(user);
    }

    @Override
    public UserDto updateProfile(Long userId, UserDto updateUser) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("No user found with id: " + userId));

        user.setAge(updateUser.getAge());
        user.setEmail(updateUser.getEmail());
        user.setGender(updateUser.getGender());
        user.setHeight(updateUser.getHeight());
        user.setName(updateUser.getName());
        user.setWeight(updateUser.getWeight());
        user.setImageUrl(updateUser.getImageUrl());
        user.setPhoneNumber(updateUser.getPhoneNumber());

        User savedUser = userRepository.save(user);

        return userToUserDto(savedUser);
    }

    @Override
    public void updateProfileImage(Long userId, String imageUrl) {

    }

    @Override
    public void updatePhoneNumber(Long userId, Long phoneNumber) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("No user found with id: " + userId));
        user.setPhoneNumber(phoneNumber);
      userRepository.save(user);
    }

    @Override
    public void changePassword(Long userId, String oldPassword, String newPassword) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("No user found with id: " + userId));
        if(!passwordEncoder.matches(oldPassword,user.getPassword())){
            throw new InvalidPasswordException("Password are incorrect");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("No user found with id: " + userId));
    userRepository.delete(user);
    }
}
