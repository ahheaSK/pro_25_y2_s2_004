package com.pro_25_y2_s2_004.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pro_25_y2_s2_004.entity.RoleEntity;
import com.pro_25_y2_s2_004.service.RoleService;


@RestController
@RequestMapping("/roles")
public class RoleController {


    // Call service method to get all roles
    // RoleService roleService = new RoleServiceImpl();
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping()
    public String getAllRoles() {
        // Implementation for retrieving all roles
        return roleService.getAllRoles();
    }

    @PostMapping()
    public RoleEntity postMethod_create(@RequestBody RoleEntity entity) {
        //TODO: process POST request
        
        return roleService.create(entity);
    }
    


}
