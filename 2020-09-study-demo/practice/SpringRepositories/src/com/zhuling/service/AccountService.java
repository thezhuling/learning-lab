package com.zhuling.service;

import com.zhuling.bean.Account;

/**
 * @program: SpringRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-08-28 01:25
 */
public interface AccountService {
    void addAccount(Account account);

    void updateAccount(Account account);

    void transfer(Account rollIn_account, Account rollOut_account);
}
