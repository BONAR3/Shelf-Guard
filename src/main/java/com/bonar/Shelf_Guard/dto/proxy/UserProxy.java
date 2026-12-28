package com.bonar.Shelf_Guard.dto.proxy;

import com.bonar.Shelf_Guard.entities.Business;
import com.bonar.Shelf_Guard.entities.Role;
import com.bonar.Shelf_Guard.enums.AccountStatus;
import com.bonar.Shelf_Guard.enums.UserType;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
@RequiredArgsConstructor
public class UserProxy {
    private UUID id;
    private String fullName;
    private String email;
    private String password;
    private UserType userType;
    private AccountStatus status;
    private Business business;
    private Set<Role> roles;
    LocalDateTime createdDate;
    LocalDateTime updatedDate;
}
