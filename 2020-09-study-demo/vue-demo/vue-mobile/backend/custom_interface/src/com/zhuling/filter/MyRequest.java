package com.zhuling.filter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/**
 * @program: bookstore
 * @description: 封装处理get/post请求中文乱码问题
 * @author: Zhuling
 * @create: 2019-05-30 12:08
 */
public class MyRequest extends HttpServletRequestWrapper {

    private HttpServletRequest httpServletRequest;

    private boolean hasEncode;


    public MyRequest(HttpServletRequest httpServletRequest) {
        super(httpServletRequest);
        this.httpServletRequest = httpServletRequest;
    }

    @Override
    public Map getParameterMap() {
        // 获取请求方式
        String method = httpServletRequest.getMethod();
        if (method.equalsIgnoreCase("post")) {
            // 处理post乱码
            try {
                httpServletRequest.setCharacterEncoding("utf-8");
                return httpServletRequest.getParameterMap();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        } else if (method.equalsIgnoreCase("get")) {
            // 处理get乱码
            Map<String, String[]> parameterMap = httpServletRequest.getParameterMap();
            if (!hasEncode) { //确保get手动编码逻辑只运行一次
                for (String parameterName : parameterMap.keySet()) {
                    String[] values = parameterMap.get(parameterName);
                    if (values != null) {
                        for (int i = 0; i < values.length; i++) {
                            try {
                                values[i] = new String(values[i].getBytes("ISO-8859-1"), "utf-8");
                            } catch (UnsupportedEncodingException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
                hasEncode = true;
            }
            return parameterMap;
        }
        return super.getParameterMap();
    }

    @Override
    public String getParameter(String name) {
        Map<String, String[]> parameterMap = getParameterMap();
        String[] values = parameterMap.get(name);
        return values == null ? null : values[0];
    }

    @Override
    public String[] getParameterValues(String name) {
        Map<String, String[]> parameterMap = getParameterMap();
        return parameterMap.get(name);
    }
}
