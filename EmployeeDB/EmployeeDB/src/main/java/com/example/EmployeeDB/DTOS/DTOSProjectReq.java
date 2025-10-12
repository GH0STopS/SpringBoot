package com.example.EmployeeDB.DTOS;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DTOSProjectReq {
    private String projectName;
    private String projectDesc;
}
