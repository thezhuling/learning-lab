package com.zhuling.keywords.service;

import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-03 20:05
 */
public interface KeyWordsService {
    void insertKeyWordsList(ArrayList<ArrayList<JSONObject>> list);

    List<JSONObject> getKeyWordsItemsList(JSONObject param);

    void removeKeyWords(JSONObject param);
}
