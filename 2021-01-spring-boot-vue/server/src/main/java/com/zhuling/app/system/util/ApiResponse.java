package com.zhuling.app.system.util;

import com.zhuling.app.system.enums.CodeEnum;
import lombok.Data;

@Data
public class ApiResponse<T> {

    private int code;
    private String message;
    private T data;

    public static final String SUCCESS = "success";


    public ApiResponse() {
    }

    public ApiResponse(CodeEnum code, String message, T data) {
        this.code = code.getCode();
        this.message = message;
        this.data = data;
    }

    public ApiResponse(CodeEnum code, String message) {
        this.code = code.getCode();
        this.message = message;
    }

    public ApiResponse<T> success(String message, T bizData) {
        this.code(CodeEnum.SUCCESS);
        this.message(message);
        this.data(bizData);
        return this;
    }

    public ApiResponse<T> success(String message) {
        return success(message, null);
    }

    public ApiResponse<T> success() {
        return success(CodeEnum.SUCCESS.toString(), null);
    }


    public ApiResponse<T> fail(CodeEnum errorCodeEnum, String message) {
        this.code = errorCodeEnum.getCode();
        this.message = message;
        return this;
    }

    public ApiResponse<T> code(CodeEnum code) {
        this.code = code.getCode();
        return this;
    }

    public ApiResponse<T> message(String message) {
        this.message = message;
        return this;
    }

    public ApiResponse<T> data(T bizData) {
        this.data = bizData;
        return this;
    }
}