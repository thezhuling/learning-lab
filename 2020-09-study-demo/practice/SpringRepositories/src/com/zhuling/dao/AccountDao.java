package com.zhuling.dao;

import com.zhuling.bean.Account;

/**
 * @program: SpringRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-08-28 01:24
 */
public interface AccountDao {
    void addAccount(Account account);

    void updateAccount(Account account);

    public void rollIn(Account account);

    public void rollOut(Account account);
}
