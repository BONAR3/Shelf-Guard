package com.bonar.Shelf_Guard.auth;

import com.bonar.Shelf_Guard.dto.request.LoginRequest;
import com.bonar.Shelf_Guard.dto.request.NewOwnerRequest;
import com.bonar.Shelf_Guard.dto.response.ApiResponse;
import com.bonar.Shelf_Guard.dto.response.LoginResponse;
import com.bonar.Shelf_Guard.service.serviceInterface.BusinessOwnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.ok("Login successful", authService.login(request));
    }

    @PostMapping("/register/owner")
    public ApiResponse<LoginResponse> registerOwner(@Valid @RequestBody NewOwnerRequest request) {
        return ApiResponse.created("Account created", authService.register(request));
    }

    @Operation(security = @SecurityRequirement(name = "bearerAuth"))
    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        String response = authService.logout();
        return ApiResponse.ok(response, null);
    }
}
