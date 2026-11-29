package com.zhuling.service;

import com.zhuling.dao.CarouselMapDao;
import com.zhuling.dao.CarouselMapDaoImp;
import com.zhuling.domain.CarouselMap;

import java.util.List;

/**
 * @program: bookstore
 * @description: userService
 * @author: Zhuling
 * @create: 2019-05-28 21:54
 */
public class CarouselMapService {
    private CarouselMapDao userDao = new CarouselMapDaoImp();
    public List<CarouselMap> getCarouselMapList() {
        return userDao.getCarouselMapList();
    }
}
