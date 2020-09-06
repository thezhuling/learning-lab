package com.zhuling.transaction.service;

import com.zhuling.transaction.mapper.AccountMapper;
import com.zhuling.transaction.po.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @program: SpringDemo
 * @description:
 * @author: Zhuling
 * @create: 2019-11-19 21:49
 */

@Service("accountService")
public class AccountServiceImp implements AccountService {
    @Autowired
    @Qualifier("accountMapper")
    private AccountMapper accountMapper;

    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT)
    @Override
    public void transfer(Account rollOut_account, Account rollIn_account) {
        accountMapper.transfer_out(rollOut_account);
        // 断电
        int i = 1 / 0;
        accountMapper.transfer_in(rollIn_account);
    }
}
