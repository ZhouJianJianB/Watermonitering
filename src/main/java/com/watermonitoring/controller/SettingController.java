package com.watermonitoring.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.watermonitoring.entity.Setting;
import com.watermonitoring.service.ISettingService;
import com.watermonitoring.utils.Result;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresAuthentication;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author sorrymaker
 * @since 2021-11-10
 */
@RestController
@RequestMapping("/setting")
@CrossOrigin
public class SettingController {
    @Autowired
    private ISettingService settingService;

    @PostMapping("/addsetting")
    @RequiresRoles("admin")
    public Result addsetting(@RequestBody Setting setting) {
        Setting setting1 = settingService.getOne(new QueryWrapper<Setting>().eq("id",setting.getId()).eq("date", setting.getDate()).eq("starttime", setting.getStarttime()).eq("endtime", setting.getEndtime()));

        if(setting1==null){
            settingService.save(new Setting(setting.getId(),setting.getDate(), setting.getStarttime(), setting.getEndtime(), setting.getFlowmax(), setting.getTimemax()));
        }else{
            settingService.update(new UpdateWrapper<Setting>().eq("id",setting.getId()).eq("date", setting.getDate()).eq("starttime", setting.getStarttime()).eq("endtime", setting.getEndtime()).set("flowmax",setting.getFlowmax()).set("timemax",setting.getTimemax()));
        }

        return Result.succ("监控参数设置信息提交成功");
    }

    @GetMapping("/querysetting")
//    @RequiresRoles(value={"user","admin"},logical= Logical.OR)
    public Result querysetting(String id) {
        List<Setting> settingList = settingService.list(new QueryWrapper<Setting>().eq("id",id));
        return Result.succ(settingList);
    }

    @PostMapping("/deletesetting")
    @RequiresRoles("admin")
    public Result deletesetting(@RequestBody Setting setting){
        boolean remove = settingService.remove(new QueryWrapper<Setting>().eq("id",setting.getId()).eq("date", setting.getDate()).eq("starttime", setting.getStarttime()).eq("endtime", setting.getEndtime()));
        if (remove){
            return Result.succ("监控参数设置信息删除成功");
        }else{
            return Result.fail("监控参数设置信息删除失败，请检查日期时间是否填写正确");
        }

    }
}
