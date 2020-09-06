package com.zhuling.test;

import com.zhuling.bean.Account;
import com.zhuling.service.AccountService;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * @program: SpringRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-08-28 01:28
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:applicationContext.xml")
public class Test {
    @Autowired
    private AccountService accountService;

    @org.junit.Test
    public void test() {
        Account in_account = new Account();
        in_account.setAccount_id(2);
        in_account.setAccount_balance(100.0);
        Account out_account = new Account();
        out_account.setAccount_id(1);
        out_account.setAccount_balance(100.0);
        accountService.transfer(in_account, out_account);
    }
}
