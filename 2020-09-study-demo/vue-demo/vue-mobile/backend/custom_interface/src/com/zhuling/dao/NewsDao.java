package com.zhuling.dao;

import com.zhuling.domain.News;

import java.util.List;

/**
 * @program: custom_interface
 * @description: NewsDao
 * @author: Zhuling
 * @create: 2019-08-07 02:18
 */
public interface NewsDao {
    public List<News> getNewsList();
    public News getNewsInfoById(String news_id);
}
