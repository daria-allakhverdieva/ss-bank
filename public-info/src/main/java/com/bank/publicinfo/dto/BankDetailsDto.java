package com.bank.publicinfo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankDetailsDto {
    private Long id;
    private Long bik;
    private Long inn;
    private Integer corAccount;
    private String name;
    private String city;
    private String jointStockCompany;
    private byte[] photo;
    private List<LicenseDto> licenses;
    private List<CertificateDto> certificates;
}
