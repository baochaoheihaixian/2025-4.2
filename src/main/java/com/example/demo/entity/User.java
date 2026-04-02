package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.*;

@TableName("sys_user")   // 指定数据库表名
public class User {

    @TableId(type = IdType.AUTO)   // 主键自增（对应 PostgreSQL SERIAL）
    private Long id;

    private String username;   // 用户名

    private String password;   // 密码

    // 无参构造（MyBatis-Plus 需要）
    public User() {}

    // 有参构造（可选）
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // ---- getter / setter ----
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // 可选：toString 方便调试
    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "', password='***'}";
    }
}