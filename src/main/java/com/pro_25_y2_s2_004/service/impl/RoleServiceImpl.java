package com.pro_25_y2_s2_004.service.impl;

import org.springframework.stereotype.Service;

import com.pro_25_y2_s2_004.entity.RoleEntity;
import com.pro_25_y2_s2_004.repository.RoleRepository;
import com.pro_25_y2_s2_004.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {
    
    private final RoleRepository roleRepository;
    
    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public String getAllRoles() {
        // Implementation for retrieving all roles
        return "All roles retrieved successfully";  
    }

    @Override
    public RoleEntity create(RoleEntity roleEntity) {
        return roleRepository.save(roleEntity);

    }

}
