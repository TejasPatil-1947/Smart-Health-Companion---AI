package com.Tracker.Repository;

import com.Tracker.Entity.Vital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VitalRepository extends JpaRepository<Vital,Long> {

    List<Vital> findByUserId(Long userId);

    List<Vital> findByUserIdAndType(Long userId, String type);
}
