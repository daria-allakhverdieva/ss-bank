package com.bank.publicinfo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "atms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Atm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "address", nullable = false, length = 255)
    private String address;

    @Column(name = "start_of_work", nullable = false)
    private LocalTime start_of_work;

    @Column(name = "end_of_work", nullable = false)
    private LocalTime end_of_work;

    @Column(name = "all_hours", nullable = false)
    private boolean all_hours;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;
}
