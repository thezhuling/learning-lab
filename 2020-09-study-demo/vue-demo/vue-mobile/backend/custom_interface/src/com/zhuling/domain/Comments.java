package com.zhuling.domain;

import java.io.Serializable;

/**
 * @program: custom_interface
 * @description: 评论实体类
 * @author: Zhuling
 * @create: 2019-08-12 00:43
 */
public class Comments implements Serializable {
    public int comments_id;
    public int news_id;
    public String comments_username;
    public String comments_content;
    public String comments_add_time;

    public int getComments_id() {
        return comments_id;
    }

    public void setComments_id(int comments_id) {
        this.comments_id = comments_id;
    }

    public int getNews_id() {
        return news_id;
    }

    public void setNews_id(int news_id) {
        this.news_id = news_id;
    }

    public String getComments_username() {
        return comments_username;
    }

    public void setComments_username(String comments_username) {
        this.comments_username = comments_username;
    }

    public String getComments_content() {
        return comments_content;
    }

    public void setComments_content(String comments_content) {
        this.comments_content = comments_content;
    }

    public String getComments_add_time() {
        return comments_add_time;
    }

    public void setComments_add_time(String comments_add_time) {
        this.comments_add_time = comments_add_time;
    }

    @Override
    public String toString() {
        return "Comments{" +
                "comments_id=" + comments_id +
                ", news_id=" + news_id +
                ", comments_username='" + comments_username + '\'' +
                ", comments_content='" + comments_content + '\'' +
                ", comments_add_time='" + comments_add_time + '\'' +
                '}';
    }
}
