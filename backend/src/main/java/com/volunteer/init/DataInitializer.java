package com.volunteer.init;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.volunteer.module.user.entity.SysUser;
import com.volunteer.module.user.mapper.SysUserMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    private final SysUserMapper userMapper;
    private final PasswordEncoder encoder;
    public DataInitializer(SysUserMapper userMapper, PasswordEncoder encoder) {
        this.userMapper = userMapper;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        Long count = userMapper.selectCount(new LambdaQueryWrapper<>());
        if (count != null && count > 0) return;
        create("admin", "admin123", "ADMIN", "系统管理员");
        create("organizer", "123456", "ORGANIZER", "测试组织方");
        create("volunteer", "123456", "VOLUNTEER", "测试志愿者");
    }

    private void create(String username, String pwd, String role, String nickname) {
        SysUser u = new SysUser();
        u.setUsername(username);
        u.setPassword(encoder.encode(pwd));
        u.setNickname(nickname);
        u.setRole(role);
        u.setStatus(1);
        u.setDeleted(0);
        LocalDateTime now = LocalDateTime.now();
        u.setCreateTime(now);
        u.setUpdateTime(now);
        userMapper.insert(u);
    }
}
