package com.zhuling.transaction.service;

import com.zhuling.transaction.po.Account;

/**
 * @program: SpringDemo
 * @description:
 * @author: Zhuling
 * @create: 2019-11-19 21:47
 */
public interface AccountService {
    void transfer(Account rollOut_account, Account rollIn_account);
}
