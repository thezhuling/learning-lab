package com.zhuling.mapper.account;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-17 08:25
 */
@Repository("accountDao")
public interface AccountDao {
    List<JSONObject> getAccountList(JSONObject param);

    int restLoginState(JSONObject param);

    void setAccountDefault(JSONObject param);

    int removeAccountLoginTask(int account_id);

    int removeAccount(int account_id);

}
