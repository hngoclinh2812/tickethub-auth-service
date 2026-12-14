package com.cdtn.tickethub.auth.user;

import java.util.Locale;

import com.cdtn.tickethub.auth.common.ConflictException;
import com.cdtn.tickethub.auth.common.UnauthorizedException;
import com.cdtn.tickethub.auth.user.AuthRequests.Login;
import com.cdtn.tickethub.auth.user.AuthRequests.Register;
import com.cdtn.tickethub.auth.user.AuthRequests.TokenResponse;
import com.cdtn.tickethub.auth.user.AuthRequests.UserView;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final JwtIssuer jwt;

    /** Đăng ký xong trả luôn token, FE không cần gọi login thêm lần nữa. */
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public TokenResponse register(@Valid @RequestBody Register req) {
        String email = normalize(req.email());
        if (users.existsByEmail(email)) {
            throw new ConflictException("Email đã được đăng ký");
        }
        User user;
        try {
            user = users.saveAndFlush(User.create(email, passwordEncoder.encode(req.password()),
                    req.fullName().trim(), req.phone().trim()));
        } catch (DataIntegrityViolationException e) {
            // Hai request đăng ký cùng email chạy song song: ràng buộc UNIQUE chặn request sau
            throw new ConflictException("Email đã được đăng ký");
        }
        return token(user);
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody Login req) {
        User user = users.findByEmail(normalize(req.email()))
                .filter(u -> passwordEncoder.matches(req.password(), u.getPasswordHash()))
                .orElseThrow(() -> new UnauthorizedException("Sai email hoặc mật khẩu"));
        return token(user);
    }

    private TokenResponse token(User user) {
        return new TokenResponse(jwt.issue(user), "Bearer", jwt.ttlSeconds(), UserView.from(user));
    }

    private static String normalize(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
