package com.bank.publicinfo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "certificates")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kpp", unique = true, nullable = false)
    private Long kpp;

    @Column(name = "cor_account", unique = true, nullable = false)
    private Integer corAccount;

    @Lob
    @Column(name = "photo", columnDefinition = "bytea")
    private byte[] photo;

    @Column(name = "city", length = 180)
    private String city;

    @Column(name = "joint_stock_company", length = 15)
    private String jointStockCompany;

    @Column(name = "name", length = 80)
    private String name;

    @ManyToOne
    @JoinColumn(name = "bank_details_id", nullable = false)
    private BankDetails bankDetails;
}
