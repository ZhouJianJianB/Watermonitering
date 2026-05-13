package com.watermonitoring.service.impl;

import com.watermonitoring.entity.Setting;
import com.watermonitoring.mapper.SettingMapper;
import com.watermonitoring.service.ISettingService;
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
public class SettingServiceImpl extends ServiceImpl<SettingMapper, Setting> implements ISettingService {

}
