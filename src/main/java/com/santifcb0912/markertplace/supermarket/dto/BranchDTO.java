package com.santifcb0912.markertplace.supermarket.dto;

import lombok.*;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter
@Builder
public class BranchDTO {
    private Long branchId;
    private String name;
    private String location;
    private String manager;
    private String phoneNumber;
    private String openingHours;

}
