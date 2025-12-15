package com.Tracker.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;
    private String dose;
    private String time;
    private String note;

    @ManyToOne
    private User user;

    @OneToMany(mappedBy = "medicine", cascade = CascadeType.ALL)
    private List<MedicationLog> medicationLog = new ArrayList<>();
}
