package com.bank.publicinfo.dto;

import com.bank.publicinfo.entity.BankDetails;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LicenseDto {
    private Long id;
    private byte[] photo;
    private BankDetails bank_details_id;
}
