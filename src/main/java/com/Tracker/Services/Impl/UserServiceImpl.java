package com.Tracker.Services.Impl;

import com.Tracker.Entity.Role;
import com.Tracker.Entity.User;
import com.Tracker.Entity.Vital;
import com.Tracker.Exception.*;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.EmailService;
import com.Tracker.Services.ImageUploader;
import com.Tracker.Services.UserService;
import com.Tracker.Services.VitalService;
import com.Tracker.dtos.UpdatePassword;
import com.Tracker.dtos.UserDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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

    @Autowired
    private EmailService emailService;

    @Autowired
    private VitalService vitalService;

    @Autowired
    private ImageUploader imageUploader;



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
        try {
            emailService.sendMail(user.getEmail(),"Registration Done Successfully","Hi "+user.getName()+" welcome to Smart health AI");
        }catch (Exception e){
            throw new RuntimeException("Problem with sending email");
        }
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
        user.setPhoneNumber(updateUser.getPhoneNumber());

        User savedUser = userRepository.save(user);

        try {
            emailService.sendMail(updateUser.getEmail(),"Profile updated successfully","Hi, "+updateUser.getName()+" Your profile has been updated successfully..");
        }catch (EmailException e){
            throw new EmailException("Fail to send email: " + updateUser.getEmail());
        }

        return userToUserDto(savedUser);
    }

    @Override
    public void updateProfileImage(Long userId, MultipartFile file) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        if(user.getImageUrl() != null && !user.getImageUrl().isBlank()){
            imageUploader.deleteByUrl(user.getImageUrl());
        }
        String updatedImgUrl = imageUploader.uploadUserProfileImage(userId, file);
        user.setImageUrl(updatedImgUrl);
        userRepository.save(user);
    }


    public String buildPrompt(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("user not found with id"));
        List<Vital> vitals = vitalService.getAllVitals(userId);
        StringBuilder prompt = new StringBuilder();
        prompt.append("User info:\n");
        prompt.append("Name: ").append(user.getName()).append("\n");
        prompt.append("Age: ").append(user.getAge()).append("\n");
        prompt.append("Vitals:\n");
        for (Vital v : vitals) {
            prompt.append(v.getType()).append(": ").append(v.getValue1()).append("\n");
        }
        prompt.append("Please provide health advice based on these vitals.");
        return prompt.toString();
    }

    @Override
    public void updatePhoneNumber(Long userId, Long phoneNumber) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("No user found with id: " + userId));
        user.setPhoneNumber(phoneNumber);
      userRepository.save(user);
    }

    @Override
    public void changePassword(Long userId, UpdatePassword updatePassword) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("No user found with id: " + userId));
        if(!passwordEncoder.matches(updatePassword.getOldPassword(),user.getPassword())){
            throw new InvalidPasswordException("Password are incorrect");
        }
        user.setPassword(passwordEncoder.encode(updatePassword.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("No user found with id: " + userId));
        userRepository.delete(user);
    }
}
