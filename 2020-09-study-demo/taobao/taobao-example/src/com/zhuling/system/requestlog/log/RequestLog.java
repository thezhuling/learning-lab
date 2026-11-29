package com.zhuling.system.requestlog.log;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-06 22:44
 */
public class RequestLog {
    // 日志id
    private Integer log_id;
    // 请求发起时间
    private String request_start_time;
    // 当前操作人id
    private String login_user;
    // 当前操作人ip
    private String login_ip;
    // 操作请求的链接
    private String request_url;
    // 执行的模块
    private String module;
    // 执行的方法
    private String method;
    // 执行操作时间
    private Long execute_time;
    // 描述
    private String description;
    // 该操作状态，1表示成功，-1表示失败！
    private Short execute_state;

    public Integer getLog_id() {
        return log_id;
    }

    public void setLog_id(Integer log_id) {
        this.log_id = log_id;
    }

    public String getRequest_start_time() {
        return request_start_time;
    }

    public void setRequest_start_time(String request_start_time) {
        this.request_start_time = request_start_time;
    }

    public String getLogin_user() {
        return login_user;
    }

    public void setLogin_user(String login_user) {
        this.login_user = login_user;
    }

    public String getLogin_ip() {
        return login_ip;
    }

    public void setLogin_ip(String login_ip) {
        this.login_ip = login_ip;
    }

    public String getRequest_url() {
        return request_url;
    }

    public void setRequest_url(String request_url) {
        this.request_url = request_url;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Long getExecute_time() {
        return execute_time;
    }

    public void setExecute_time(Long execute_time) {
        this.execute_time = execute_time;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Short getExecute_state() {
        return execute_state;
    }

    public void setExecute_state(Short execute_state) {
        this.execute_state = execute_state;
    }

    @Override
    public String toString() {
        return "RequestLog{" +
                "log_id=" + log_id +
                ", request_start_time='" + request_start_time + '\'' +
                ", login_user='" + login_user + '\'' +
                ", login_ip='" + login_ip + '\'' +
                ", request_url='" + request_url + '\'' +
                ", module='" + module + '\'' +
                ", method='" + method + '\'' +
                ", execute_time=" + execute_time +
                ", description='" + description + '\'' +
                ", execute_state=" + execute_state +
                '}';
    }
}
