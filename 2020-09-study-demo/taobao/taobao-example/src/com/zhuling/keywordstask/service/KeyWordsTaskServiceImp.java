package com.zhuling.keywordstask.service;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.mapper.keywordstask.KeyWordsTaskDao;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-05 20:25
 */

@Service("keyWordsTaskService")
public class KeyWordsTaskServiceImp implements KeyWordsTaskService {
    @Resource
    private KeyWordsTaskDao keyWordsTaskDao;

    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT, rollbackFor = RuntimeException.class)
    @Override
    public void insertKeyWordsTaskList(ArrayList<JSONObject> list) {
        keyWordsTaskDao.insertKeyWordsTaskList(list);
    }

    @Override
    public void removeKeyWordsTaskByKeyWordsId(int key_words_id) {
        keyWordsTaskDao.removeKeyWordsTaskByKeyWordsId(key_words_id);
    }
}
