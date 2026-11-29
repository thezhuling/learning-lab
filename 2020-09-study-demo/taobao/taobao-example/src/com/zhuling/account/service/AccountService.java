package com.zhuling.account.service;

import com.alibaba.fastjson.JSONObject;

import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-17 08:23
 */
public interface AccountService {
    List<JSONObject> getAccountList(JSONObject param);

    int restLoginState(JSONObject account_id);

    void setAccountDefault(JSONObject param);

    void removeAccount(JSONObject param);
}
