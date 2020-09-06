package com.zhuling.mapper.items;

import org.springframework.stereotype.Repository;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-08 18:57
 */
@Repository("itemsDao")
public interface ItemsDao {
    void removeItemsById(int items_id);
}
