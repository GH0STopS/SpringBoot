package com.example.EmployeeDB.Service;

import com.example.EmployeeDB.DTOS.DTOSDeptReq;
import com.example.EmployeeDB.DTOS.DTOSDeptRes;

import java.util.List;

public interface DeptService {
    DTOSDeptRes create(DTOSDeptReq dtosDeptReq);
    List<DTOSDeptRes> get();
}
