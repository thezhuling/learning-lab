package com.zhuling.service;

import com.zhuling.bean.Account;
import com.zhuling.dao.AccountDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @program: SpringRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-08-28 01:26
 */

@Service("accountService")
public class AccountServiceImpl implements AccountService {

    @Autowired
    @Qualifier("accountDao")
    private AccountDao accountDao;

    @Override
    public void addAccount(Account account) {
        accountDao.addAccount(account);
    }

    @Override
    public void updateAccount(Account account) {
        accountDao.updateAccount(account);
    }

    @Override
//    @Transactional(propagation = Propagation.REQUIRED,isolation = Isolation.DEFAULT)
    public void transfer(Account rollIn_account, Account rollOut_account) {
        accountDao.rollIn(rollIn_account);
        int i = 1 / 0;
        accountDao.rollOut(rollOut_account);
    }


}
