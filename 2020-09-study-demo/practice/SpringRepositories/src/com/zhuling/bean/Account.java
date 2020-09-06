package com.zhuling.bean;

/**
 * @program: SpringRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-08-28 18:21
 */
public class Account {
    private Integer account_id;
    private String account_name;
    private Double account_balance;

    public Integer getAccount_id() {
        return account_id;
    }

    public void setAccount_id(Integer account_id) {
        this.account_id = account_id;
    }

    public String getAccount_name() {
        return account_name;
    }

    public void setAccount_name(String account_name) {
        this.account_name = account_name;
    }

    public Double getAccount_balance() {
        return account_balance;
    }

    public void setAccount_balance(Double account_balance) {
        this.account_balance = account_balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "account_id=" + account_id +
                ", account_name='" + account_name + '\'' +
                ", account_balance=" + account_balance +
                '}';
    }
}
