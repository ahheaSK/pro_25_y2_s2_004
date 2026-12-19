package com.pro_25_y2_s2_004.service.impl;

import java.util.List;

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
    public   List<RoleEntity> getAllRoles() {
        // Implementation for retrieving all roles
        return roleRepository.findAll();
    }

    @Override
    public RoleEntity create(RoleEntity roleEntity) {
        return roleRepository.save(roleEntity);

    }

    @Override
    public RoleEntity getById(int id) {
        // TODO Auto-generated method stub
        return roleRepository.findById(id).orElse(null);
    }

    @Override
    public RoleEntity update(int id, RoleEntity roleEntity) {
        
        RoleEntity existingRole = roleRepository.findById(id).orElse(null);
        
        if (existingRole != null) {
            existingRole.setName(roleEntity.getName());
            existingRole.setDescription(roleEntity.getDescription());
            return roleRepository.save(existingRole);
        }
        return null;
    }

    @Override
    public void delete(int id) {
        RoleEntity existingRole = roleRepository.findById(id).orElse(null);
        if (existingRole != null) {
            roleRepository.delete(existingRole);
        }
    }

}
