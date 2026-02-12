package org.sammy.controller;

import org.sammy.requestdto.DepartmentRequestDTO;
import org.sammy.responsedto.DepartmentResponseDTO;
import org.sammy.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    DepartmentService departmentService;


    @PostMapping("/save")
    public DepartmentResponseDTO create(@RequestBody DepartmentRequestDTO departmentRequestDTO) {
       return departmentService.createDepartment(departmentRequestDTO);
    }

    @GetMapping("/all")
    public List<DepartmentResponseDTO> getAll() {
        return departmentService.allDepartments();
    }

    @DeleteMapping("/delete/{departmentId}")
    public void delete(@PathVariable String departmentId) {
        departmentService.deleteDepartment(departmentId);
    }

    @PatchMapping("update/{departmentId}")
    public DepartmentResponseDTO update(@PathVariable String departmentId,
                                        @RequestBody DepartmentRequestDTO departmentRequestDTO) {
        return departmentService.updateDepartment(departmentId,departmentRequestDTO);
    }
}
