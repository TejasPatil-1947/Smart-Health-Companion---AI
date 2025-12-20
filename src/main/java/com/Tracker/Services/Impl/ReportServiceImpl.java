package com.Tracker.Services.Impl;

import com.Tracker.Entity.Report;
import com.Tracker.Entity.User;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.ReportRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.ReportService;
import com.Tracker.Services.UserService;
import com.Tracker.dtos.UserDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public List<Report> findByUserId(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id  not found"));
        return user.getReports();
    }
}
