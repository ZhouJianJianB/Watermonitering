package com.watermonitoring.service.impl;

import com.watermonitoring.entity.DeviceData;
import com.watermonitoring.entity.DeviceDatadto;
import com.watermonitoring.mapper.DeviceDataMapper;
import com.watermonitoring.service.IDeviceDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author sorrymaker
 * @since 2021-11-10
 */
@Service
public class DeviceDataServiceImpl extends ServiceImpl<DeviceDataMapper, DeviceData> implements IDeviceDataService {

    @Autowired
    DeviceDataMapper deviceDataMapper;

    @Override
    public List<DeviceData> querytimedevicedata(DeviceDatadto deviceDatadto) {
        return deviceDataMapper.querytimedevicedata(deviceDatadto);
    }
}
