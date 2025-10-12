package com.example.EmployeeDB.DTOS;


import com.example.EmployeeDB.Model.Employee;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DTOSProjectRes {
    private Long id;
    private String projectName;
    private String projectDesc;
}
