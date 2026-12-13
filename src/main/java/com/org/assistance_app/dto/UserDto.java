package com.org.assistance_app.dto;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.org.assistance_app.entity.Department;
import com.org.assistance_app.entity.Role;

public record UserDto (
            Long id,
        String username,
        String email,
        Role role,
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) String password,
        Set<Department> department
        
){}
