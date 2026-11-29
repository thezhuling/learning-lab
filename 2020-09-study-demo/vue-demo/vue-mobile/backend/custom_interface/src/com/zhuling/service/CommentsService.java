package com.zhuling.service;

import com.zhuling.dao.CommentsDao;
import com.zhuling.dao.CommentsDaoImp;
import com.zhuling.domain.Comments;

import java.util.List;

/**
 * @program: custom_interface
 * @description: CommentsService
 * @author: Zhuling
 * @create: 2019-08-12 00:49
 */
public class CommentsService {
    private CommentsDao commentsDao = new CommentsDaoImp();

    public List<Comments> getComments(int news_id) {
        return commentsDao.getComments(news_id);
    }

    public boolean addComment(Comments comments) {
        return commentsDao.addComment(comments);
    }
}
