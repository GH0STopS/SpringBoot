package com.example.EmployeeDB.DTOS;

import com.example.EmployeeDB.Model.Asset;
import com.example.EmployeeDB.Model.Dept;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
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
    @NotBlank(message = "Name should not be blank")
    private String name;
    @Min(value = 18,message = "Minimum age should be 18")
    @Max(value = 60, message = "Maximum age should be 60")
    private Integer age;
    @NotBlank(message = "Username should not be blank")
    private String userName;
    @NotBlank(message = "Provide Password")
    private String password;
    private Asset asset;
    private Dept dept;
}
