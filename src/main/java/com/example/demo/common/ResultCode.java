package com.example.demo.common;

public enum ResultCode {
    SUCCESS(200, "成功"),
    USER_HAS_EXISTED(400, "用户名已存在"),
    USER_NOT_EXIST(404, "用户不存在"),
    PASSWORD_ERROR(401, "密码错误");

    private Integer code;
    private String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    public Integer getCode() { return code; }
    public String getMessage() { return message; }
}