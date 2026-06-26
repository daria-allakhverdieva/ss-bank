package com.bank.publicinfo.dto;

import com.bank.publicinfo.entity.Branch;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtmDto {
    private Long id;
    private String address;
    private LocalTime start_of_work;
    private LocalTime end_of_work;
    private boolean all_hours;
    private Branch branch;
}
