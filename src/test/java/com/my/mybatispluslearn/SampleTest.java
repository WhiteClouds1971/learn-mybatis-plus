package com.my.mybatispluslearn;

import java.util.List;

import com.my.mybatispluslearn.mapper.UserMapper;
import com.my.mybatispluslearn.entity.User;
import com.my.mybatispluslearn.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

@SpringBootTest
public class SampleTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    public void testSelect(){
        List<User> users = userMapper.selectList(null);
//        Assert.isTrue(5 == users.size(),"");
        users.forEach(System.out::println);
    }
}
