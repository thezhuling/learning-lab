package com.zhuling.transaction.mapper;

import com.zhuling.transaction.po.Account;
import org.springframework.stereotype.Repository;

/**
 * @program: SpringDemo
 * @description:
 * @author: Zhuling
 * @create: 2019-11-19 21:35
 */
@Repository("accountMapper")
public interface AccountMapper {
    void transfer_in(Account account);

    void transfer_out(Account account);
}
