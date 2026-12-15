package com.my.mybatispluslearn;

import java.util.Map;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.my.mybatispluslearn.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class WrapperTest {
    @Test
    void allEq() {

        System.out.println(Db.list(
                Wrappers.lambdaQuery(User.class)
                        .allEq(
                                Map.of(User::getId, 1, User::getAge, 28)
                        )
        ));

        Wrappers.lambdaQuery(User.class)
                .eqOrIsNull(User::getId,null);
    }
}
