package com.wzy.store.mapper;

import com.wzy.store.entity.User;

/**
 * 用户创建模块接口
 */
public interface UserMapper {
    /**
     * 插入用户的数据
     * @param user 用户数据
     * @return 受影响的行数（在增、删、改都有受影响的行数，根据返回值来判断是否执行成功）
     */
    Integer insert(User user);

    /**
     * 根据用户名来查询用户数据
     * @param username 用户名
     * @return 找到返回用户数据，否则返回null值
     */
    User FindByUsername(String username);
}
