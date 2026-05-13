package com.watermonitoring.service.impl;

import com.watermonitoring.entity.Device;
import com.watermonitoring.mapper.DeviceMapper;
import com.watermonitoring.service.IDeviceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author sorrymaker
 * @since 2021-11-10
 */
@Service
public class DeviceServiceImpl extends ServiceImpl<DeviceMapper, Device> implements IDeviceService {

}
