package com.zhuling.po;

/**
 * @program: MyBatisRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-11-15 21:25
 */
public class Order {
    private int order_id;
    private int user_id;
    private int order_status;
    private String orders_number;
    private String register_date;

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getOrder_status() {
        return order_status;
    }

    public void setOrder_status(int order_status) {
        this.order_status = order_status;
    }

    public String getOrders_number() {
        return orders_number;
    }

    public void setOrders_number(String orders_number) {
        this.orders_number = orders_number;
    }

    public String getRegister_date() {
        return register_date;
    }

    public void setRegister_date(String register_date) {
        this.register_date = register_date;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    @Override
    public String toString() {
        return "Order{" +
                "order_id=" + order_id +
                ", user_id=" + user_id +
                ", order_status=" + order_status +
                ", orders_number='" + orders_number + '\'' +
                ", register_date='" + register_date + '\'' +
                '}';
    }
}
