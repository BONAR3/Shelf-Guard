package com.bonar.Shelf_Guard.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;
import java.util.UUID;

public record StaffInviteRequest(@NotBlank @Email String email,
                                 @NotNull Long roleId,
                                 @NotEmpty Set<UUID> locationId) {
}
