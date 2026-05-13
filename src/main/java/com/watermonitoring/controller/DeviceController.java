package com.watermonitoring.controller;


import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.watermonitoring.entity.Device;
import com.watermonitoring.entity.DeviceDto;
import com.watermonitoring.entity.DeviceEdit;
import com.watermonitoring.service.IDeviceService;
import com.watermonitoring.utils.Result;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresAuthentication;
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
@RequestMapping("/device")
@CrossOrigin
public class DeviceController {

    @Autowired
    IDeviceService deviceService;

    @PostMapping("/adddevice")
    @RequiresRoles("admin")
    public Result adddevice(@RequestBody DeviceDto deviceDto){
        if (deviceService.saveOrUpdate(new Device(deviceDto.getId(), deviceDto.getAddress(), "off", "off"))){
            return Result.succ("添加设备信息成功");
        }else {
            return Result.succ("添加设备信息失败，请重新提交");
        }
    }

    @GetMapping("/querydevice")
    @RequiresRoles(value={"user","admin"},logical= Logical.OR)
    public Result querydevice(){
        List<Device> devicelist = deviceService.list();
        return Result.succ(devicelist);
    }

    @PostMapping("/editdevice")
    @RequiresRoles("admin")
    public Result editdevice(@RequestBody DeviceEdit deviceEdit){
        deviceService.update(new UpdateWrapper<Device>().eq("id",deviceEdit.getEditbeforeid()).set("id",deviceEdit.getId()).set("address",deviceEdit.getAddress()));
        return Result.succ("设备信息修改成功");
    }

    @GetMapping("/deletedevice")
    public Result deletedevice(String id){
        deviceService.removeById(id);
        return Result.succ("设备"+id+"删除成功");
    }
}
