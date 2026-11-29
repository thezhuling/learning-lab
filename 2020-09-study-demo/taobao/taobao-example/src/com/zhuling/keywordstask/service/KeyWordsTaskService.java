package com.zhuling.keywordstask.service;

import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-05 20:24
 */
public interface KeyWordsTaskService {
    void insertKeyWordsTaskList(ArrayList<JSONObject> list);

    void removeKeyWordsTaskByKeyWordsId(int key_words_id);
}
