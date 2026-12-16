package com.volunteer.module.auth.controller;

import com.volunteer.common.Result;
import com.volunteer.common.BusinessException;
import com.volunteer.common.ResultCode;
import com.volunteer.module.auth.dto.LoginRequest;
import com.volunteer.module.auth.dto.RegisterRequest;
import com.volunteer.module.auth.service.AuthService;
import com.volunteer.security.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final JwtUtil jwtUtil;
    public AuthController(AuthService authService, JwtUtil jwtUtil) { this.authService = authService; this.jwtUtil = jwtUtil; }

    @PostMapping("/register")
    public Result<Map<String, Object>> register(@Valid @RequestBody RegisterRequest req) {
        return Result.ok(authService.register(req));
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@Valid @RequestBody LoginRequest req) {
        return Result.ok(authService.login(req));
    }

    @PostMapping("/refresh")
    public Result<Map<String, Object>> refresh(@RequestBody Map<String, String> body) {
        String rt = body.get("refreshToken");
        if (rt == null || rt.isBlank()) throw new BusinessException(ResultCode.BAD_REQUEST, "refreshToken 不能为空");
        try {
            Claims c = jwtUtil.parse(rt);
            if (!"refresh".equals(c.get("type", String.class))) throw new BusinessException(ResultCode.UNAUTHORIZED, "令牌类型错误");
            Long uid = Long.valueOf(c.getSubject());
            String role = c.get("role", String.class);
            Map<String, Object> data = new HashMap<>();
            data.put("accessToken", jwtUtil.createAccessToken(uid, role));
            data.put("expiresIn", 7200);
            return Result.ok(data);
        } catch (BusinessException e) { throw e; }
        catch (Exception e) { throw new BusinessException(ResultCode.UNAUTHORIZED, "refreshToken 无效或已过期"); }
    }

    @PostMapping("/logout")
    public Result<Void> logout() { return Result.ok(); }
}
