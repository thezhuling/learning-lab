package com.zhuling.test;

import com.zhuling.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @program: bookstore
 * @description: 测试类
 * @author: Zhuling
 * @create: 2019-05-27 23:01
 */
public class Test {
    public static void main(String[] args) {
        testDataBaseConnection();
    }

    private static void testDataBaseConnection() {
        Connection connection =  C3P0Util.getConnection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("select * from product.use;");
            boolean b = preparedStatement.execute();
            System.out.println(b);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
