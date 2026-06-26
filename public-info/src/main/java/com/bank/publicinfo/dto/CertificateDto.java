package com.bank.publicinfo.dto;

import com.bank.publicinfo.entity.BankDetails;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CertificateDto {
    private Long id;
    private Long kpp;
    private Integer corAccount;
    private byte[] photo;
    private String city;
    private String jointStockCompany;
    private String name;
    private BankDetails bankDetails;
}
