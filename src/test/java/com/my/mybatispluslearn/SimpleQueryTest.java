package com.my.mybatispluslearn;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.baomidou.mybatisplus.extension.toolkit.SimpleQuery;
import com.my.mybatispluslearn.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SimpleQueryTest {
    @Test
    void list() {
        List<User> list = SimpleQuery.list(
                Wrappers.<User>lambdaQuery().gt(User::getAge, 25),
                obj -> obj,
                System.out::println
                );

        System.out.println(list);
    }

    @Test
    void keyMap() {
        Map<Long, User> longUserMap = SimpleQuery.keyMap(
                Wrappers.<User>lambdaQuery().gt(User::getId, 1),
                User::getId,
                System.out::println
        );

        System.out.println(longUserMap);
    }

    @Test
    void map() {
        System.out.println(SimpleQuery.map(
                Wrappers.<User>lambdaQuery().eq(User::getId, 1),
                User::getId,
                User::getName
        ));
    }

    @Test
    void group() {
        System.out.println(SimpleQuery.group(
                Wrappers.<User>lambdaQuery().eq(User::getId, 1),
                User::getId
        ));
    }

    @Test
    void DB() {

    }
}
