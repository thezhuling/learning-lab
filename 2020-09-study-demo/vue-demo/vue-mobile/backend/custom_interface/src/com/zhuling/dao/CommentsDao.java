package com.zhuling.dao;

import com.zhuling.domain.Comments;

import java.util.List;

/**
 * @program: custom_interface
 * @description: CommentsDao接口
 * @author: Zhuling
 * @create: 2019-08-12 00:46
 */
public interface CommentsDao {
    public List<Comments> getComments(int news_id);
    public boolean addComment(Comments comments);
}
