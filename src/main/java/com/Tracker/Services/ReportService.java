package com.Tracker.Services;

import com.Tracker.Entity.Report;

import java.util.List;

public interface ReportService {


    List<Report> findByUserId(Long userId);
}
