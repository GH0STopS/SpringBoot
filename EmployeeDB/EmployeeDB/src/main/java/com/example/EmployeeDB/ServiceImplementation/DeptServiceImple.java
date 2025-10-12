package com.example.EmployeeDB.ServiceImplementation;

import com.example.EmployeeDB.DTOS.DTOSDeptReq;
import com.example.EmployeeDB.DTOS.DTOSDeptRes;
import com.example.EmployeeDB.Model.Dept;
import com.example.EmployeeDB.Repo.DeptRepo;
import com.example.EmployeeDB.Service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeptServiceImple implements DeptService {

    @Autowired
    private DeptRepo deptRepo;

    @Override
    public DTOSDeptRes create(DTOSDeptReq dtosDeptReq) {
        Dept dept = Dept.builder()
                .dept_name(dtosDeptReq.getDept_name())
                .build();
        Dept saveDept = deptRepo.save(dept);
        return DTOSDeptRes.builder()
                .id(saveDept.getId())
                .dept_name(saveDept.getDept_name())
                .build();
    }

    @Override
    public List<DTOSDeptRes> get() {
        List<Dept> dept = deptRepo.findAll();
        return dept.stream().map(e->{
            return DTOSDeptRes.builder()
                    .id(e.getId())
                    .dept_name(e.getDept_name())
                    .build();
        }).collect(Collectors.toList());
    }
}
