package com.bank.publicinfo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "branches")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "address", nullable = false, length = 370)
    private String address;

    @Column(name = "phone", nullable = false)
    private Long phone_number;

    @Column(name = "city", nullable = false, length = 250)
    private String city;

    @Column(name = "start_of_work", nullable = false)
    private LocalTime start_of_work;

    @Column(name = "end_of_work", nullable = false)
    private LocalTime end_of_work;

    @OneToMany(mappedBy = "branch",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private List<Atm> atms = new ArrayList<>();
}
