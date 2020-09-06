package com.zhuling.controller;
import com.zhuling.domain.Comments;
import com.zhuling.service.CommentsService;
import com.zhuling.utils.BasicTools;
import net.sf.json.JSONObject;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/**
 * @program: custom_interface
 * @description: 添加新闻评论
 * @author: Zhuling
 * @create: 2019-08-12 01:19
 */
public class AddComments extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json; charset=utf-8");
        Comments comments = new Comments();
        String callback = request.getParameter("callback");
        JSONObject responseInfo = new JSONObject();
        try {
            BeanUtils.populate(comments, request.getParameterMap());
            comments.setComments_add_time(BasicTools.getForDate("yyyy-MM-dd HH:mm:ss"));
            CommentsService commentsService = new CommentsService();
            if (commentsService.addComment(comments)) {
                responseInfo.put("code", 1);
                responseInfo.put("msg", "添加评论成功");
            } else {
                responseInfo.put("code", 0);
                responseInfo.put("msg", "添加评论失败");
            }

            String result = callback + "("+responseInfo.toString()+")";
            OutputStream outputStream = response.getOutputStream();
            outputStream.write(result.getBytes("utf-8"));
            outputStream.flush();
            outputStream.close();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e) {
            e.printStackTrace();
        }
    }
}
