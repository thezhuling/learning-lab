package com.zhuling.domain;

import java.io.Serializable;

/**
 * @program: custom_interface
 * @description: 新闻实体类
 * @author: Zhuling
 * @create: 2019-08-07 02:07
 */
public class News implements Serializable {
    private Integer news_id;
    private String news_img_url;
    private String news_title;
    private Integer news_click_num;
    private String news_add_time;
    private String news_content;

    public Integer getNews_id() {
        return news_id;
    }

    public void setNews_id(Integer news_id) {
        this.news_id = news_id;
    }

    public String getNews_img_url() {
        return news_img_url;
    }

    public void setNews_img_url(String news_img_url) {
        this.news_img_url = news_img_url;
    }

    public String getNews_title() {
        return news_title;
    }

    public void setNews_title(String news_title) {
        this.news_title = news_title;
    }

    public Integer getNews_click_num() {
        return news_click_num;
    }

    public void setNews_click_num(Integer news_click_num) {
        this.news_click_num = news_click_num;
    }

    public String getNews_add_time() {
        return news_add_time;
    }

    public void setNews_add_time(String news_add_time) {
        this.news_add_time = news_add_time;
    }

    public String getNews_content() {
        return news_content;
    }

    public void setNews_content(String news_content) {
        this.news_content = news_content;
    }
}
