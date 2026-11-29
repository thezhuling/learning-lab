package com.zhuling.dao;

import com.zhuling.domain.CarouselMap;
import com.zhuling.utils.C3P0Util;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.util.List;

/**
 * @program: bookstore
 * @description: UserDao实现类
 * @author: Zhuling
 * @create: 2019-05-27 23:24
 */
public class CarouselMapDaoImp implements CarouselMapDao {

    @Override
    public List<CarouselMap> getCarouselMapList() {
        String sql = "select map_id,map_img,map_url from custom_interface.carousel_map;";
        QueryRunner queryRunner = new QueryRunner(C3P0Util.getDataSource());
        try {
            return queryRunner.query(sql,new BeanListHandler<CarouselMap>(CarouselMap.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


}
