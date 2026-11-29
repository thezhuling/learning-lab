package com.zhuling.mapper.keywords;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-03 20:07
 */
@Repository("keyWordsDao")
public interface KeyWordsDao {
    List<JSONObject> getKeyWordsItemsList(JSONObject param);

    void insertKeyWordsList(ArrayList<JSONObject> list);

    int removeKeyWordsById(int key_words_id);
}
