package com.example.EmployeeDB.ServiceImplementation;

import com.example.EmployeeDB.DTOS.DTOSEmployeeReq;
import com.example.EmployeeDB.DTOS.DTOSEmployeeRes;
import com.example.EmployeeDB.Model.Employee;
import com.example.EmployeeDB.Repo.EmployeeRepo;
import com.example.EmployeeDB.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImple implements EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public DTOSEmployeeRes create(DTOSEmployeeReq dtosEmployeeReq) {
        Employee employee = Employee.builder()
                .age(dtosEmployeeReq.getAge())
                .role(dtosEmployeeReq.getRole())
                .asset(dtosEmployeeReq.getAsset())
                .dept(dtosEmployeeReq.getDept())
                .emp_name(dtosEmployeeReq.getName())
                .build();
        Employee employeeSave = employeeRepo.save(employee);

        return DTOSEmployeeRes.builder()
                .name(employeeSave.getEmp_name())
                .id(employeeSave.getId())
                .age(employeeSave.getAge())
                .asset(employeeSave.getAsset())
                .dept(employeeSave.getDept())
                .role(employeeSave.getRole())
                .build();
    }

    @Override
    public List<DTOSEmployeeRes> get() {
        List<Employee> employees = employeeRepo.findAll();
        return employees.stream().map(e->{
            return DTOSEmployeeRes.builder()
                    .role(e.getRole())
                    .name(e.getEmp_name())
                    .id(e.getId())
                    .asset(e.getAsset())
                    .dept(e.getDept())
                    .age(e.getAge())
                    .build();
        }).collect(Collectors.toList());
    }
}
