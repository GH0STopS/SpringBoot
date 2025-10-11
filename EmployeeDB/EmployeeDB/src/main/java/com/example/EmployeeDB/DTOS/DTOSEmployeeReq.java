package com.example.EmployeeDB.DTOS;

import com.example.EmployeeDB.Model.Asset;
import com.example.EmployeeDB.Model.Dept;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DTOSEmployeeReq {
    private String name;
    private Integer age;
    private String role;
    private Asset asset;
    private Dept dept;
}
