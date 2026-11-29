package com.zhuling.dao;

import com.zhuling.domain.CarouselMap;
import com.zhuling.domain.News;
import com.zhuling.utils.C3P0Util;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.util.List;

/**
 * @program: custom_interface
 * @description: NewsDaoImp
 * @author: Zhuling
 * @create: 2019-08-07 02:20
 */
public class NewsDaoImp implements NewsDao {
    @Override
    public List<News> getNewsList() {
        String sql = "select news_id,news_img_url,news_title,news_click_num,news_add_time from custom_interface.news order by news_add_time desc;";
        QueryRunner queryRunner = new QueryRunner(C3P0Util.getDataSource());
        try {
            return queryRunner.query(sql,new BeanListHandler<News>(News.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public News getNewsInfoById(String news_id) {
        String sql = "select news_id,news_img_url,news_title,news_click_num,news_content,news_add_time from custom_interface.news where news_id = ? ;";
        QueryRunner queryRunner = new QueryRunner(C3P0Util.getDataSource());
        try {
            return queryRunner.query(sql,new BeanHandler<News>(News.class),news_id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
