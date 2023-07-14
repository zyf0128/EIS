package com.zhuyin.app.controller;

import com.zhuyin.app.entity.User;
import com.zhuyin.app.service.UserService;
import com.zhuyin.app.util.Result;
import com.zhuyin.app.util.TokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 不解风情又何妨
 * @since 2023-04-15
 */
@Slf4j
@RestController
@RequestMapping("api/user")
public class UserController {
    @Autowired
    private UserService userService;

    @RequestMapping("login")
    public Result login(String username, String password) {
        User user = userService.login(username, password);
        if (user.getId() == -1) {
            log.error("用户不存在");
            return Result.fail(user.getId(), user.getUsername());
        }
        if (user.getId() == -2) {
            log.error("账号或者密码错误");
            return Result.fail(user.getId(), user.getPassword());
        }
        //登录成功之后: 将 Token 和 一些用户信息 也返回给前端.
        Map<String, Object> userMap = new HashMap<>(2);
        userMap.put("user", user);
        userMap.put("token", TokenUtil.build(user));
        log.info("登陆成功");
        return Result.ok(0, "登录成功", userMap);
    }

    @RequestMapping("add")
    public Result add(@RequestBody User user) {
        log.info("{}", user);
        int i = userService.insert(user);
        if (i < 0) {
            return Result.fail();
        }
        return Result.ok(0, "添加成功");
    }

    /**
     * 用户删除
     *
     * @return 响应结果
     */
    @RequestMapping("delete")
    public Result delete(@RequestParam Integer id) {
        boolean b = userService.removeById(id);
        if (!b) {
            return Result.fail();
        }
        return Result.ok(0, "删除成功");
    }

    @RequestMapping("list")
    public Result list() {
        List<User> list = userService.list();
        return Result.ok(list);
    }

    @RequestMapping("edit")
    public Result edit(User user) {
        boolean b = userService.edit(user);
        return b ? Result.ok() : Result.fail();
    }

    @RequestMapping("changePassword")
    public Result changePassword(String username, String password) {
        Boolean b = userService.updateByUserName(username, password);
        return b ? Result.ok() : Result.fail();
    }
}

