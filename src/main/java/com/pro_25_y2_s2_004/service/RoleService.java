package com.pro_25_y2_s2_004.service;

import java.util.List;

import com.pro_25_y2_s2_004.entity.RoleEntity;

public interface RoleService {

    List<RoleEntity> getAllRoles();
    RoleEntity create(RoleEntity roleEntity);   
    RoleEntity getById(int id);
    RoleEntity update(int id, RoleEntity roleEntity);

    void delete(int id);
}

