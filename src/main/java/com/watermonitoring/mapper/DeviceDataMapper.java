package com.watermonitoring.mapper;

import com.watermonitoring.entity.DeviceData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.watermonitoring.entity.DeviceDatadto;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author sorrymaker
 * @since 2021-11-10
 */
@Repository
@Mapper
public interface DeviceDataMapper extends BaseMapper<DeviceData> {
    List<DeviceData> querytimedevicedata(DeviceDatadto deviceDatadto);
}
