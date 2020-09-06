package com.zhuling.mapper.keywordstask;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-05 20:26
 */
@Repository("keyWordsTaskDao")
public interface KeyWordsTaskDao {
    void insertKeyWordsTaskList(ArrayList<JSONObject> list);

    void removeKeyWordsTaskByKeyWordsId(int key_words_id);
}
