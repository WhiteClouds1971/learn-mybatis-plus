package com.my.mybatispluslearn.repository;

import com.baomidou.mybatisplus.extension.repository.IRepository;
import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.my.mybatispluslearn.entity.User;
import com.my.mybatispluslearn.mapper.UserMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository extends CrudRepository<UserMapper, User> implements IRepository<User> {
}
