package com.cdtn.tickethub.auth.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public final class AuthRequests {

    private AuthRequests() {
    }

    public record Register(
            @NotBlank @Email @Size(max = 200) String email,
            @NotBlank @Size(min = 6, max = 72) String password,
            @NotBlank @Size(max = 100) String fullName,
            @NotBlank @Pattern(regexp = "^[0-9+ ]{8,20}$", message = "Số điện thoại không hợp lệ") String phone) {
    }

    public record Login(@NotBlank String email, @NotBlank String password) {
    }

    public record UserView(Long id, String email, String fullName, String phone) {

        static UserView from(User u) {
            return new UserView(u.getId(), u.getEmail(), u.getFullName(), u.getPhone());
        }
    }

    public record TokenResponse(String accessToken, String tokenType, long expiresIn, UserView user) {
    }
}
