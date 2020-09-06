package com.zhuling.items.service;

import com.zhuling.mapper.items.ItemsDao;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-08 18:56
 */
@Service("itemsService")
public class ItemsServiceImp implements ItemsService {
    @Resource
    private ItemsDao itemsDao;

    @Override
    public void removeItemsById(int items_id) {
        itemsDao.removeItemsById(items_id);
    }
}
