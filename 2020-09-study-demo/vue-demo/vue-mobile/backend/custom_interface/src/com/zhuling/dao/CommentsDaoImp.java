package com.zhuling.dao;

import com.zhuling.domain.Comments;
import com.zhuling.utils.C3P0Util;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.util.List;

/**
 * @program: custom_interface
 * @description: CommentsDao实现类
 * @author: Zhuling
 * @create: 2019-08-12 00:48
 */
public class CommentsDaoImp implements CommentsDao {
    @Override
    public List<Comments> getComments(int news_id) {
        String sql = "select comments_id,comments_username,comments_content,comments_add_time from comments where news_id = ? order by comments_id desc;";
        QueryRunner queryRunner = new QueryRunner(C3P0Util.getDataSource());
        try {
            return queryRunner.query(sql,new BeanListHandler<Comments>(Comments.class),news_id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean addComment(Comments comments) {
        String sql = "insert into comments (news_id, comments_username, comments_content, comments_add_time) VALUES (?,?,?,?);";
        QueryRunner queryRunner = new QueryRunner(C3P0Util.getDataSource());
        try {
             int rows = queryRunner.update(sql,comments.getNews_id(),comments.getComments_username(),comments.getComments_content(),comments.getComments_add_time());
             return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
