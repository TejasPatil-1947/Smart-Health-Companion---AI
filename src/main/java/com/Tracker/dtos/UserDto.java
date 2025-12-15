package com.Tracker.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    private String name;
    private String email;
    private int age;
    private double weight;
    private double height;
    private String gender;
    private Long phoneNumber;
    private String imageUrl;
}
