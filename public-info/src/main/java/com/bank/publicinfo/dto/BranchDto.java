package com.bank.publicinfo.dto;

import com.bank.publicinfo.entity.Atm;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BranchDto {
    private Long id;
    private String address;
    private Long phone_number;
    private String city;
    private LocalTime start_of_work;
    private LocalTime end_of_work;
    private List<AtmDto> atms;

}
