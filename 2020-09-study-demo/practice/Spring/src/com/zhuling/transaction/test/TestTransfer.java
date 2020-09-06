package com.zhuling.transaction.test;

import com.zhuling.transaction.po.Account;
import com.zhuling.transaction.service.AccountService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * @program: SpringDemo
 * @description:
 * @author: Zhuling
 * @create: 2019-11-19 21:51
 */

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:applicationContext.xml")
public class TestTransfer {
    @Autowired
    @Qualifier("accountService")
    private AccountService accountService;

    @Test
    public void test() {
        Account rollOut_account = new Account();
        rollOut_account.setUser_id(2);
        rollOut_account.setMoney(100);

        Account rollIn_account = new Account();
        rollIn_account.setUser_id(1);
        rollIn_account.setMoney(100);
        accountService.transfer(rollOut_account, rollIn_account);
    }
}
