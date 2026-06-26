package com.bank.publicinfo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bank_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "bik", unique = true, nullable = false)
    private Long bik;

    @Column(name = "inn", unique = true, nullable = false)
    private Long inn;

    @Column(name = "kpp", unique = true, nullable = false)
    private Long kpp;

    @Column(name = "cor_account", unique = true)
    private Integer corAccount;

    @Column(name = "name", nullable = false, unique = true, length = 80)
    private String name;

    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @Column(name = "joint_stock_company", nullable = false, length = 50)
    private String jointStockCompany;

    @Lob
    @Column(columnDefinition = "bytea")
    private byte[] photo;

    @OneToMany(mappedBy="bankDetails")
    private List<License> licenses;

    @OneToMany(mappedBy="bankDetails")
    private List<Certificate> certificates;
}
