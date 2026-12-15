package com.my.mybatispluslearn;

import java.util.Arrays;
import java.util.HashMap;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.my.mybatispluslearn.entity.User;
import com.my.mybatispluslearn.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MapperTest {
    @Autowired
    UserMapper userMapper;

    @Test
    public void insert(){
        System.out.println(userMapper.insert(
                User.builder().name("6789").email("ghjk").build()
        ));
    }

    @Test
    void delete() {
        System.out.println(userMapper.delete(
                Wrappers.<User>lambdaQuery()
                        .gt(User::getAge, 25)
        ));

        System.out.println(userMapper.deleteByIds(
                Arrays.asList(1, 2, 3)
        ));

        HashMap<String , Object> objectObjectHashMap = new HashMap<>();
        objectObjectHashMap.put("name","6789");

        System.out.println(userMapper.deleteByMap(objectObjectHashMap));
    }

    @Test
    void update() {
        User user = User.builder().name("6789").age(87).email("tyui").build();
        userMapper.update(
                Wrappers.<User>lambdaUpdate()
                        .set(User::getAge,87)
                        .gt(User::getAge,25)
        );
        userMapper.update(user,Wrappers.lambdaUpdate());
    }
}
