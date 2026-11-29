package com.zhuling.keywords.service;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.items.service.ItemsService;
import com.zhuling.keywordstask.service.KeyWordsTaskService;
import com.zhuling.mapper.keywords.KeyWordsDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-03 20:08
 */
@Service("keyWordsService")

public class KeyWordsServiceImp implements KeyWordsService {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);
    @Resource
    private KeyWordsDao keyWordsDao;
    @Resource
    private KeyWordsTaskService keyWordsTaskService;
    @Resource
    private ItemsService itemsService;

    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT, rollbackFor = RuntimeException.class)
    @Override
    public void insertKeyWordsList(ArrayList<ArrayList<JSONObject>> list) {
        try {
            for (ArrayList<JSONObject> keyWordsList : list) {
                keyWordsDao.insertKeyWordsList(keyWordsList);
                keyWordsTaskService.insertKeyWordsTaskList(keyWordsList);
            }
        } catch (Exception e) {
            logger.error(e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<JSONObject> getKeyWordsItemsList(JSONObject param) {
        return keyWordsDao.getKeyWordsItemsList(param);
    }

    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT, rollbackFor = RuntimeException.class)
    @Override
    public void removeKeyWords(JSONObject param) {
        try {
            int row_match = keyWordsDao.removeKeyWordsById(param.getIntValue("key_words_id"));
            if (row_match > 0) keyWordsTaskService.removeKeyWordsTaskByKeyWordsId(param.getIntValue("key_words_id"));
            if (param.getIntValue("items_id") != 0) itemsService.removeItemsById(param.getIntValue("items_id"));
        } catch (Exception e) {
            logger.error(e);
            throw new RuntimeException(e);
        }
    }
}
