package com.Tracker.Controller;

import com.Tracker.Entity.User;
import com.Tracker.Services.ImageUploader;
import com.Tracker.Services.UserService;
import com.Tracker.Services.VitalService;
import com.Tracker.dtos.UpdatePassword;
import com.Tracker.dtos.UserDto;
import org.checkerframework.checker.units.qual.A;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private VitalService vitalService;

    @Autowired
    private ImageUploader imageUploader;


    @GetMapping("/allUsers")
    public ResponseEntity<List<User>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUser());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long userId){
        return new ResponseEntity<>(userService.getUserById(userId), HttpStatus.OK);
    }


    @GetMapping("/email")
    public ResponseEntity<UserDto> getUserByEmail(@RequestParam String email){
        return new ResponseEntity<>(userService.getUserByEmail(email), HttpStatus.OK);
    }

    @PutMapping("/updateProfile/{userId}")
    public ResponseEntity<UserDto> updateProfile(@PathVariable Long userId,@RequestBody UserDto userDto) {
        return new ResponseEntity<>(userService.updateProfile(userId, userDto), HttpStatus.OK);
    }

    @PutMapping("/updateProfileImg/{userId}")
    public ResponseEntity<?> updateProfileImage(@PathVariable Long userId,@RequestParam MultipartFile file){
        userService.updateProfileImage(userId, file);
        return ResponseEntity.ok(
                Map.of(
                        "message", "Profile image updated successfully"
                )
        );
    }

    @PostMapping("/uploadImg/s3/{userId}")
    public ResponseEntity<?> uploadProfileImage(@PathVariable Long userId, @RequestParam MultipartFile file){
        String imageUrl = imageUploader.uploadUserProfileImage(userId, file);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Profile image uploaded successfully",
                        "imageUrl", imageUrl
                )
        );
    }

    @PostMapping("/updatePhoneNumber/{userId}")
    public ResponseEntity<?> updatePhoneNumber(@PathVariable Long userId, @RequestParam Long phoneNumbe){;
        userService.updatePhoneNumber(userId,phoneNumbe);
        return new ResponseEntity<>(Map.of("message","Phone number updated successfully"),HttpStatus.OK);
    }

    @PostMapping("/updatePassword/{userId}")
    public ResponseEntity<?> changePassword(@PathVariable Long userId, @RequestBody UpdatePassword updatePassword){
        userService.changePassword(userId,updatePassword);
        return new ResponseEntity<>("Password Updated Successfully",HttpStatus.OK   );
    }

    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Long userId){
        userService.deleteUser(userId);
        return new ResponseEntity<>("User deleted successfully",HttpStatus.OK   );
    }

    @GetMapping("/ai/{userId}")
    public ResponseEntity<String > suggestResponse(@PathVariable  Long userId){
        return new ResponseEntity<>(userService.buildPrompt(userId),HttpStatus.OK);
    }





}
