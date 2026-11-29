package com.zhuling.dao;

import com.zhuling.bean.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;

/**
 * @program: SpringRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-08-28 01:24
 */
@Repository("accountDao")
public class AccountDaoImpl implements AccountDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void addAccount(Account account) {
        String sql = "insert into test.account(account_name,account_balance) values(?,?);";
        this.jdbcTemplate.update(sql, account.getAccount_name(), account.getAccount_balance());
    }

    @Override
    public void updateAccount(Account account) {
        String sql = "update test.account set account_name = ?, account_balance = ? where account_id = ?";
        this.jdbcTemplate.update(sql, account.getAccount_name(), account.getAccount_balance(), account.getAccount_id());
    }

    @Override
    public void rollIn(Account account) {
        String sql = "update test.account set account_balance = account_balance + ? where account_id = ?";
        this.jdbcTemplate.update(sql, account.getAccount_balance(), account.getAccount_id());
    }

    @Override
    public void rollOut(Account account) {
        String sql = "update test.account set account_balance = account_balance - ? where account_id = ?";
        this.jdbcTemplate.update(sql, account.getAccount_balance(), account.getAccount_id());
    }
}
