package com.example.EmployeeDB.ServiceImplementation;

import com.example.EmployeeDB.Config.SecurityConfig;
import com.example.EmployeeDB.DTOS.DTOSEmployeeReq;
import com.example.EmployeeDB.DTOS.DTOSEmployeeRes;
import com.example.EmployeeDB.Model.Dept;
import com.example.EmployeeDB.Model.Employee;
import com.example.EmployeeDB.Model.Role;
import com.example.EmployeeDB.Repo.DeptRepo;
import com.example.EmployeeDB.Repo.EmployeeRepo;
import com.example.EmployeeDB.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImple implements EmployeeService{
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private DeptRepo deptRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public DTOSEmployeeRes create(DTOSEmployeeReq dtosEmployeeReq) {
        Dept dept = deptRepo.findByDeptName(dtosEmployeeReq.getDept().getDept_name())
                .orElseGet(()->{
                    Dept newDept = Dept.builder()
                            .dept_name(dtosEmployeeReq.getDept().getDept_name()).build();
                    return deptRepo.save(newDept);
                });

        Employee employee = Employee.builder()
                .age(dtosEmployeeReq.getAge())
                .role(Role.USER)
                .password(passwordEncoder.encode(dtosEmployeeReq.getPassword()))
                .asset(dtosEmployeeReq.getAsset())
                .dept(dept)
                .emp_name(dtosEmployeeReq.getName())
                .build();
        Employee employeeSave = employeeRepo.save(employee);

        return DTOSEmployeeRes.builder()
                .name(employeeSave.getEmp_name())
                .id(employeeSave.getId())
                .age(employeeSave.getAge())
                .asset(employeeSave.getAsset())
                .dept(employeeSave.getDept())
                .role(String.valueOf(employeeSave.getRole()))
                .build();
    }

    @Override
    public List<DTOSEmployeeRes> get() {
        List<Employee> employees = employeeRepo.findAll();
        return employees.stream().map(e->{
            return DTOSEmployeeRes.builder()
                    .role(String.valueOf(e.getRole()))
                    .name(e.getEmp_name())
                    .id(e.getId())
                    .asset(e.getAsset())
                    .dept(e.getDept())
                    .age(e.getAge())
                    .build();
        }).collect(Collectors.toList());
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return employeeRepo.findByUserName(username).orElseThrow(()->new UsernameNotFoundException("Invalid Username!"));
    }
}
