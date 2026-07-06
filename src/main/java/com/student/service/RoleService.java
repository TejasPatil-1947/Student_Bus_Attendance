package com.student.service;

import com.student.model.Permissions;
import com.student.model.Privilege;
import com.student.model.Role;
import com.student.model.dto.request.RoleDto;
import com.student.model.dto.response.ApiResponse;

import java.util.List;
import java.util.UUID;

public interface RoleService {
    Role createRole(RoleDto roleDto);

    List<RoleDto> getAllRoles();

    List<Permissions> createPermissions(List<Permissions> permissions);

    Privilege createPrivilege(Privilege privilege);

    RoleDto getRoleByRoleName(String roleName);

    Role updateRole(RoleDto roleDto) ;

    Role findById(UUID roleId);

    ApiResponse<?> deleteRole(UUID roleId);
}
