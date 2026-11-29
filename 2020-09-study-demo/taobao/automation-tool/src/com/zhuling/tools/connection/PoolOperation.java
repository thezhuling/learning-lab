package com.zhuling.tools.connection;


import com.mchange.v2.c3p0.ComboPooledDataSource;
import com.zhuling.tools.ExceptionTools;
import org.apache.log4j.Logger;

import javax.sql.DataSource;
import java.sql.Connection;


public class PoolOperation {
    private static Logger logger = Logger.getLogger(PoolOperation.class);
    private static DataSource db0DataSource = null;

    static {
        db0DataSource = new ComboPooledDataSource("db0");
    }

    /**
     * 对象连接初始化
     *
     * @param dbName
     * @return
     */
    public static Connection getConnByPool(String dbName) {
        Connection conn = null;
        try {
            conn = db0DataSource.getConnection();
        } catch (Exception e) {
            logger.info(ExceptionTools.getErrorInfo(e));
        }
        return conn;
    }
}
