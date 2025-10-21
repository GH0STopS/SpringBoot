package com.example.EmployeeDB.Service;

import com.example.EmployeeDB.DTOS.DTOSEmployeeReq;
import com.example.EmployeeDB.DTOS.DTOSEmployeeRes;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface EmployeeService extends UserDetailsService {
    public DTOSEmployeeRes create(DTOSEmployeeReq dtosEmployeeReq);
    public List<DTOSEmployeeRes> get();
}
