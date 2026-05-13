package com.watermonitoring.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.watermonitoring.entity.DeviceData;
import com.watermonitoring.entity.DeviceDatadto;
import com.watermonitoring.service.IDeviceDataService;
import com.watermonitoring.utils.Result;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author sorrymaker
 * @since 2021-11-10
 */
@RestController
@RequestMapping("/device-data")
@CrossOrigin
public class DeviceDataController {
    @Autowired
    IDeviceDataService deviceDataService;

    @PostMapping("/querytimedevicedata")
    @RequiresRoles("admin")
    public Result querytimedevicedata(@RequestBody DeviceDatadto deviceDatadto){
        return Result.succ(deviceDataService.querytimedevicedata(deviceDatadto));
    }
}
