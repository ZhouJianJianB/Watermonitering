package com.watermonitoring.service;

import com.watermonitoring.entity.DeviceData;
import com.baomidou.mybatisplus.extension.service.IService;
import com.watermonitoring.entity.DeviceDatadto;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author sorrymaker
 * @since 2021-11-10
 */
public interface IDeviceDataService extends IService<DeviceData> {

    List<DeviceData> querytimedevicedata(DeviceDatadto deviceDatadto);
}
