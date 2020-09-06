package com.zhuling.service;

import com.zhuling.dao.NewsDao;
import com.zhuling.dao.NewsDaoImp;
import com.zhuling.domain.News;

import java.util.List;

/**
 * @program: custom_interface
 * @description: NewsService
 * @author: Zhuling
 * @create: 2019-08-07 02:18
 */
public class NewsService {
    private NewsDao newsDao = new NewsDaoImp();
    public List<News> getNewsList() {
        return newsDao.getNewsList();
    }

    public News getNewsInfoById(String news_id) {
        return newsDao.getNewsInfoById(news_id);
    }
}
