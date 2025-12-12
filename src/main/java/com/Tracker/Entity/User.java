package com.Tracker.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private int age;
    private double weight;
    private double height;
    private String gender;
    private Long phoneNumber;


    @Enumerated(EnumType.STRING)
    private Role role;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void setCreatedAt(){
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void setUpdatedAt(){
        this.updatedAt = LocalDateTime.now();
    }


}
