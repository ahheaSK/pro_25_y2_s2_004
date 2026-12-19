package com.pro_25_y2_s2_004.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public void getAllRoles() {
        // Implementation for retrieving all roles
        roleService.getAllRoles();
    }




}
