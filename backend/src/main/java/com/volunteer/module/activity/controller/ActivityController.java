package com.volunteer.module.activity.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.volunteer.common.BusinessException;
import com.volunteer.common.PageResult;
import com.volunteer.common.Result;
import com.volunteer.common.ResultCode;
import com.volunteer.module.activity.entity.Activity;
import com.volunteer.module.activity.mapper.ActivityMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activities")
public class ActivityController {
    private final ActivityMapper activityMapper;
    public ActivityController(ActivityMapper activityMapper) { this.activityMapper = activityMapper; }

    @GetMapping
    public Result<PageResult<Activity>> list(@RequestParam(defaultValue = "1") long pageNum,
                                             @RequestParam(defaultValue = "10") long pageSize,
                                             @RequestParam(required = false) String keyword,
                                             @RequestParam(required = false) Long categoryId) {
        pageSize = Math.min(Math.max(pageSize, 1), 100);
        LambdaQueryWrapper<Activity> q = new LambdaQueryWrapper<Activity>()
                .in(Activity::getStatus, 3, 4)
                .eq(Activity::getDeleted, 0)
                .eq(categoryId != null, Activity::getCategoryId, categoryId)
                .like(keyword != null && !keyword.isBlank(), Activity::getTitle, keyword)
                .orderByDesc(Activity::getCreateTime);
        Page<Activity> p = activityMapper.selectPage(new Page<>(pageNum, pageSize), q);
        return Result.ok(PageResult.of(p.getRecords(), p.getTotal(), p.getCurrent(), p.getSize()));
    }

    @GetMapping("/{id}")
    public Result<Activity> detail(@PathVariable Long id) {
        Activity a = activityMapper.selectById(id);
        if (a == null || (a.getDeleted() != null && a.getDeleted() == 1)) {
            throw new BusinessException(ResultCode.ACTIVITY_NOT_FOUND, "活动不存在");
        }
        a.setViewCount((a.getViewCount() == null ? 0 : a.getViewCount()) + 1);
        activityMapper.updateById(a);
        return Result.ok(a);
    }
}
