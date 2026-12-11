package com.my.mybatispluslearn;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.my.mybatispluslearn.entity.User;
import com.my.mybatispluslearn.repository.UserRepository;
import com.baomidou.mybatisplus.extension.repository.IRepository;
import lombok.val;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RepositoryTest {
    @Autowired
    UserRepository userRepository;

    @Test
    public void save(){
        User user = new User();
        user.setName("123");
        user.setEmail("jjj@dkkdk.com");
        userRepository.save(user);
    }

    @Test
    public void saveBatch(){
        // 假设有一组 User 实体对象
        List<User> users = Arrays.asList(
                User.builder().name("Alice").email("alice@example.com").build(),
                User.builder().name("Bob").email("bob@example.com").build(),
                User.builder().name("Charlie").email("charlie@example.com").build()
        );
        // 使用默认批次大小进行批量插入
        boolean result = userRepository.saveBatch(users, IRepository.DEFAULT_BATCH_SIZE);

        // 分两批插入
//        boolean result2 = userRepository.saveBatch(users, 2);
        if (result) {
            System.out.println("Users saved successfully.");
        } else {
            System.out.println("Failed to save users.");
        }
    }

    @Test
    public void saveOrUpdate(){
        User user = User.builder().id(1L).name("1234").email("ghjk@rew.com").build();
        userRepository.saveOrUpdate(user);

        User use2 = User.builder().id(445L).name("1234").email("ghjk@rew.com").build();
        userRepository.saveOrUpdate(use2);
    }

    @Test
    public void saveOrUpdateBatch(){
        List<User> users = Arrays.asList(
                User.builder().id(1L).name("Alice").email("alice@example.com").build(),
                User.builder().id(2L).name("Bob").email("bob@example.com").build(),
                User.builder().id(443L).name("Charlie").email("charlie@example.com").build()
        );

        userRepository.saveOrUpdateBatch(users,IRepository.DEFAULT_BATCH_SIZE);
        userRepository.saveOrUpdateBatch(users,2);
    }

    @Test
    public void remove(){
        QueryWrapper<User> q = new QueryWrapper<>();
        q.eq("id",5);
        userRepository.remove(q);

        userRepository.removeById(1);

        HashMap<String, Object> map = new HashMap<>();
        map.put("id",1);
        map.put("name","123");
        userRepository.removeByMap(map);

        userRepository.removeByIds(Arrays.asList(),true);
//        userRepository.removeByIds(Arrays.asList(),false);
    }

    @Test
    public void update(){
        User user = User.builder().name("123").age(678).email("dsa").id(1L). build();
        userRepository.update(
                new UpdateWrapper<User>()
                        .eq("id",1)
                        .set("name","ddddd")
        );

        userRepository.update(
                user,
                new UpdateWrapper<User>().eq("id",1)
        );

        userRepository.updateById(user);

        val list = Arrays.asList(
                User.builder().name("133334").id(1L).build(),
                User.builder().name("133334").id(2L).build()
        );

        userRepository.updateBatchById(list,1);
    }
}
