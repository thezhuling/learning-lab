package com.zhuling.account.service;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.mapper.account.AccountDao;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-17 08:24
 */
@Service("accountService")
public class AccountServiceImp implements AccountService {
    @Resource
    private AccountDao accountDao;

    @Override
    public List<JSONObject> getAccountList(JSONObject param) {
        return accountDao.getAccountList(param);
    }

    @Override
    public int restLoginState(JSONObject param) {
        return accountDao.restLoginState(param);
    }

    @Override
    public void setAccountDefault(JSONObject param) {
        accountDao.setAccountDefault(param);
    }

    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT, rollbackFor = RuntimeException.class)
    @Override
    public void removeAccount(JSONObject param) {
        accountDao.removeAccountLoginTask(param.getIntValue("account_id"));
        accountDao.removeAccount(param.getIntValue("account_id"));
    }
}
