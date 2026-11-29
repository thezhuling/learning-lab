package com.zhuling.example.model;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.zhuling.example.constant.ApiStatus;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @Project Example
 * @Author Juling
 * @Description ApiResult
 * @Date 2020/8/17 19:10
 **/
@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResult implements Serializable {

    private static final Map<String, String> map = new HashMap<>(1);
    private int code;
    private String message;
    private Object data;
    //    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    public static <T> ApiResult ok() {
        return ok(ApiStatus.OK.getMessage(), null);
    }


    public static <T> ApiResult ok(T data) {
        return ok(ApiStatus.OK.getMessage(), data);
    }


    public static <T> ApiResult ok(String message, T data) {

        if (message != null && data instanceof String) {
            String value = (String) data;

            map.clear();
            map.put(message, value);

            ApiResult apiResult = new ApiResult();
            apiResult.setCode(ApiStatus.OK.getCode());
            apiResult.setMessage(ApiStatus.OK.getMessage());
            apiResult.setData(map);
            apiResult.setTimestamp(LocalDateTime.now());
            return apiResult;
        }

        ApiResult apiResult = new ApiResult();
        apiResult.setCode(ApiStatus.OK.getCode());
        apiResult.setMessage(message);
        apiResult.setData(data);
        apiResult.setTimestamp(LocalDateTime.now());
        return apiResult;
    }


    public static <T> ApiResult fail(String msg) {
        return fail(msg, null);
    }

    public static <T> ApiResult fail(String message, T data) {
        ApiResult apiResult = new ApiResult();
        apiResult.setCode(ApiStatus.FAIL.getCode());
        apiResult.setMessage(message);
        apiResult.setData(data);
        apiResult.setTimestamp(LocalDateTime.now());
        return apiResult;
    }

    public static <T> ApiResult error(String message) {
        return error(message, null);
    }

    public static <T> ApiResult error(String message, T data) {
        ApiResult apiResult = new ApiResult();
        apiResult.setCode(ApiStatus.ERROR.getCode());
        apiResult.setMessage(message);
        apiResult.setData(data);
        apiResult.setTimestamp(LocalDateTime.now());
        return apiResult;
    }

    public static <T> ApiResult instance(ApiStatus apiStatus) {
        ApiResult apiResult = new ApiResult();
        apiResult.setCode(apiStatus.getCode());
        apiResult.setMessage(apiStatus.getMessage());
        apiResult.setData(null);
        apiResult.setTimestamp(LocalDateTime.now());
        return apiResult;
    }

    public boolean isFail() {
        return this.code != ApiStatus.OK.getCode();
    }

    public boolean isSuccess() {
        return this.code == ApiStatus.OK.getCode();
    }
}