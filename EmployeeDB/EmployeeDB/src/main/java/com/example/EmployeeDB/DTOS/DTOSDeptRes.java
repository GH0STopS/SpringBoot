package com.example.EmployeeDB.DTOS;


import com.example.EmployeeDB.Model.Employee;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DTOSDeptRes {

    private Long id;
    private String dept_name;
}
