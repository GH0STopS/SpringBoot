package com.example.EmployeeDB.Controller;


import com.example.EmployeeDB.Config.SecurityConfig;
import com.example.EmployeeDB.DTOS.DTOSEmployeeReq;
import com.example.EmployeeDB.DTOS.DTOSEmployeeRes;
import com.example.EmployeeDB.Model.Dept;
import com.example.EmployeeDB.Model.Employee;
import com.example.EmployeeDB.Model.Role;
import com.example.EmployeeDB.Repo.DeptRepo;
import com.example.EmployeeDB.Repo.EmployeeRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private DeptRepo deptRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<DTOSEmployeeRes> register(@Valid @RequestBody DTOSEmployeeReq dtosEmployeeReq){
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
                .userName(dtosEmployeeReq.getUserName())
                .asset(dtosEmployeeReq.getAsset())
                .dept(dept)
                .emp_name(dtosEmployeeReq.getName())
                .build();
        Employee employeeSave = employeeRepo.save(employee);

        DTOSEmployeeRes res =  DTOSEmployeeRes.builder()
                .name(employeeSave.getEmp_name())
                .id(employeeSave.getId())
                .age(employeeSave.getAge())
                .asset(employeeSave.getAsset())
                .userName(employeeSave.getUsername())
                .dept(employeeSave.getDept())
                .role(String.valueOf(employeeSave.getRole()))
                .build();

        return ResponseEntity.status(201).body(res);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Employee employee){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                      employee.getUsername(),
                      employee.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return ResponseEntity.status(200).body("Welcome "+userDetails.getUsername()+"! Login Success");
    }

}
