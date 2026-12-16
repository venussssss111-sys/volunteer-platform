package com.volunteer.module.auth.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.volunteer.common.BusinessException;
import com.volunteer.common.ResultCode;
import com.volunteer.module.auth.dto.LoginRequest;
import com.volunteer.module.auth.dto.RegisterRequest;
import com.volunteer.module.user.entity.SysUser;
import com.volunteer.module.user.mapper.SysUserMapper;
import com.volunteer.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
    private final SysUserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(SysUserMapper userMapper, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public Map<String, Object> register(RegisterRequest req) {
        Long count = userMapper.selectCount(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, req.getUsername()));
        if (count != null && count > 0) throw new BusinessException(ResultCode.USERNAME_EXISTS, "用户名已存在");
        SysUser u = new SysUser();
        u.setUsername(req.getUsername());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setNickname(req.getNickname() == null || req.getNickname().isBlank() ? req.getUsername() : req.getNickname());
        u.setPhone(req.getPhone());
        u.setRole(req.getRole());
        u.setStatus(1);
        u.setDeleted(0);
        LocalDateTime now = LocalDateTime.now();
        u.setCreateTime(now);
        u.setUpdateTime(now);
        userMapper.insert(u);
        Map<String, Object> data = new HashMap<>();
        data.put("id", u.getId());
        data.put("username", u.getUsername());
        data.put("role", u.getRole());
        return data;
    }

    public Map<String, Object> login(LoginRequest req) {
        SysUser u = userMapper.selectOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, req.getUsername()));
        if (u == null || !passwordEncoder.matches(req.getPassword(), u.getPassword())) {
            throw new BusinessException(ResultCode.LOGIN_FAILED, "用户名或密码错误");
        }
        if (u.getStatus() != null && u.getStatus() == 0) {
            throw new BusinessException(ResultCode.ACCOUNT_DISABLED, "账号已被禁用");
        }
        u.setLastLoginTime(LocalDateTime.now());
        userMapper.updateById(u);
        Map<String, Object> data = new HashMap<>();
        data.put("accessToken", jwtUtil.createAccessToken(u.getId(), u.getRole()));
        data.put("refreshToken", jwtUtil.createRefreshToken(u.getId(), u.getRole()));
        data.put("expiresIn", 7200);
        Map<String, Object> user = new HashMap<>();
        user.put("id", u.getId());
        user.put("username", u.getUsername());
        user.put("nickname", u.getNickname());
        user.put("avatar", u.getAvatar());
        user.put("role", u.getRole());
        data.put("user", user);
        return data;
    }
}
