package com.my.mybatispluslearn;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.my.mybatispluslearn.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ActiveRecordTest {
    @Test
    void entity() {
        User user = User.builder().age(12).name("hjk").build();

        user.insert();
        user.updateById();
        user.insertOrUpdate();
    }
}
