package com.volunteer.module.user.controller;

import com.volunteer.common.Result;
import com.volunteer.module.user.entity.SysUser;
import com.volunteer.module.user.mapper.SysUserMapper;
import com.volunteer.security.CurrentUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final SysUserMapper userMapper;
    public UserController(SysUserMapper userMapper) { this.userMapper = userMapper; }

    @GetMapping("/me")
    public Result<Map<String, Object>> me() {
        Long id = CurrentUser.id();
        SysUser u = userMapper.selectById(id);
        Map<String, Object> m = new HashMap<>();
        if (u != null) {
            m.put("id", u.getId());
            m.put("username", u.getUsername());
            m.put("nickname", u.getNickname());
            m.put("avatar", u.getAvatar());
            m.put("phone", u.getPhone());
            m.put("email", u.getEmail());
            m.put("gender", u.getGender());
            m.put("role", u.getRole());
        }
        return Result.ok(m);
    }
}
