package com.watermonitoring.service.impl;

import com.watermonitoring.entity.User;
import com.watermonitoring.mapper.UserMapper;
import com.watermonitoring.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author sorrymaker
 * @since 2021-11-09
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

}
