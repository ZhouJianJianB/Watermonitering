package com.watermonitoring.shiro;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.watermonitoring.entity.Role;
import com.watermonitoring.entity.User;
import com.watermonitoring.service.IUserService;
import com.watermonitoring.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AccountRealm extends AuthorizingRealm {
    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    IUserService userService;

    //为了让realm支持jwt的凭证校验
    @Override
    public boolean supports(AuthenticationToken token) {
        return token instanceof JwtToken;
    }

    //权限校验
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
//        log.info("用户进入授权");
        SimpleAuthorizationInfo authorizationInfo = new SimpleAuthorizationInfo();
        Object key = principalCollection.getPrimaryPrincipal();
        User user=new User();
        try {
            BeanUtils.copyProperties(user, key);
        } catch (Exception e) {

        }
        authorizationInfo.addRole(userService.getOne(new QueryWrapper<User>().eq("username",user.getUsername())).getRole());

        return authorizationInfo;
    }

    //登录认证校验
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
//        log.info("用户进入验证登录");
        JwtToken jwtToken = (JwtToken) token;
        //获取userId
        String userId = jwtUtil.getClaimByToken((String) jwtToken.getPrincipal()).getSubject();
        //获取用户内容
        User user = userService.getById(Long.valueOf(userId));
        if (user == null) {
            throw new UnknownAccountException("账户不存在");
        }
//        if(user.getStatus() == -1){
//            throw new LockedAccountException("账户已被锁定");
//        }

        AccountProfile profile = new AccountProfile();
        BeanUtil.copyProperties(user, profile);//将user数据转移到profile
        //用户信息  密钥token 用户名字
        return new SimpleAuthenticationInfo(profile, jwtToken.getCredentials(), getName());
    }
}
