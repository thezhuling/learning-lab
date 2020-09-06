package com.zhuling.controller;

import com.zhuling.domain.News;
import com.zhuling.service.NewsService;
import net.sf.json.JSONObject;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/**
 * @program: custom_interface
 * @description: 获取新闻列表
 * @author: Zhuling
 * @create: 2019-08-07 02:16
 */
public class GetNewsList extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json; charset=utf-8");
        String callback = request.getParameter("callback");
        JSONObject responseInfo = new JSONObject();
        NewsService service = new NewsService();
        List<News> list = service.getNewsList();
        if (list != null) {
            responseInfo.put("code", 1);
            responseInfo.put("msg", "查询成功");
            responseInfo.put("data", list);
        } else {
            responseInfo.put("code", 0);
            responseInfo.put("msg", "获取数据失败");
        }
        String result = callback + "("+responseInfo.toString()+")";
        OutputStream outputStream = response.getOutputStream();
        outputStream.write(result.getBytes("utf-8"));
        outputStream.flush();
        outputStream.close();
    }
}
