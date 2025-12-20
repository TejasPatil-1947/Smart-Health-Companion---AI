package com.Tracker.Services;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ImageUploader {

    String uploadImage(MultipartFile file);

    String uploadUserProfileImage(Long userId, MultipartFile image);

    String extractKeyFromUrl(String imageUrl);

    void deleteByUrl(String imageUrl);
}
