package com.Tracker.Services.Impl;

import com.Tracker.Entity.Report;
import com.Tracker.Entity.User;
import com.Tracker.Entity.Vital;
import com.Tracker.Exception.UserIdNotFoundException;
import com.Tracker.Repository.ReportRepository;
import com.Tracker.Repository.UserRepository;
import com.Tracker.Services.ReportService;
import com.Tracker.Services.UserService;
import com.Tracker.Services.VitalService;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GeminiService {


    private final Client client;

    private final VitalService vitalService;

    private final ReportRepository reportRepository;

    private final UserRepository userRepository;


    public String askGemini(Long userId) {

        List<Vital> vitals = vitalService.getAllVitals(userId);
        String vitalsText = formatVitalsForPrompt(vitals);

        String prompt = """
    You are a health monitoring assistant.

    The following are user health vitals collected over time.
    Each vital contains:
    - type (BP, SUGAR, HR, WEIGHT, ECG)
    - value1 and value2 (for BP: systolic/diastolic)
    - measurement time

    Rules:
    - Do NOT diagnose diseases
    - Do NOT suggest medicines
    - If values seem abnormal, advise consulting a doctor
    - Use simple language
    - Respond in bullet points

    User vitals:
    %s

    Based on these vitals, provide:
    1. Overall health summary
    2. Diet suggestions
    3. Exercise suggestions
    4. Daily precautions
    """.formatted(vitalsText);

        GenerateContentResponse response = client.models.generateContent(
                "gemini-2.5-flash",
                prompt,
                null
        );

        String text = response.text();
        Report report = new Report();
        User user = userRepository.findById(userId).orElseThrow(() -> new UserIdNotFoundException("User with id not found " + userId));
        report.setUser(user);
        report.setResult(text);
        report.setTime(LocalDateTime.now());

        reportRepository.save(report);
        return response.text();
    }


    private String formatVitalsForPrompt(List<Vital> vitals) {
        StringBuilder sb = new StringBuilder();

        for (Vital v : vitals) {
            sb.append("Vital Type: ").append(v.getType())
                    .append(", Value1: ").append(v.getValue1());

            // BP or ECG may have two values
            if (v.getValue2() > 0) {
                sb.append(", Value2: ").append(v.getValue2());
            }

            sb.append(", Measured At: ").append(v.getTime())
                    .append("\n");
        }

        return sb.toString();
    }


}
