package com.santifcb0912.markertplace.supermarket.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Entity
@Builder
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long branchId;
    private String name;
    private String location;
    private String manager;
    private String phoneNumber;
    private String openingHours;
    //@OneToMany
    //@JoinColumn(name="FK_branchId",referencedColumnName = "branchId" )
    //private List<Sale> sales;
}
