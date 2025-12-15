package com.Tracker.Services.Impl;

import com.Tracker.Entity.User;
import com.Tracker.Entity.Vital;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Exception.VitalWithIdNotFoundException;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Repository.VitalRepository;
import com.Tracker.Services.VitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VitalServiceImpl implements VitalService {

    @Autowired
    private VitalRepository vitalRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Vital addVital(Long userId, Vital vital) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        vital.setId(userId);
        return vitalRepository.save(vital);
    }

    @Override
    public Vital updateVital(Long vitalId, Vital vital) {
        Vital vital1 = vitalRepository.findById(vitalId).orElseThrow(() -> new VitalWithIdNotFoundException("Vital with id not found " + vitalId));
        vital1.setTime(vital.getTime());
        vital1.setType(vital.getType());
        vital1.setValue2(vital.getValue2());
        vital1.setValue1(vital.getValue1());
        return vitalRepository.save(vital1);
    }

    @Override
    public Vital getVitalById(Long vitalId) {
         return vitalRepository.findById(vitalId).orElseThrow(() -> new VitalWithIdNotFoundException("Vital with id not found " + vitalId));
    }

    @Override
    public List<Vital> getVitalsByUser(Long userId) {
        return vitalRepository.findByUserId(userId);
    }

    @Override
    public List<Vital> getVitalsByUserAndType(Long userId, String type) {
        return vitalRepository.findByUserIdAndType(userId,type);
    }

    @Override
    public void deleteVital(Long vitalId) {
        Vital vital = vitalRepository.findById(vitalId).orElseThrow(() -> new VitalWithIdNotFoundException("Vital with id not found " + vitalId));
        vitalRepository.delete(vital);
    }
}
