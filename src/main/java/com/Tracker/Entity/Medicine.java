package com.Tracker.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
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

    @JsonIgnore
    @OneToMany(mappedBy = "medicine", cascade = CascadeType.ALL)
    private List<MedicationLog> medicationLog = new ArrayList<>();
}
