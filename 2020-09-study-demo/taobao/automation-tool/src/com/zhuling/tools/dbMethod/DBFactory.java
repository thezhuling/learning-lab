package com.zhuling.tools.dbMethod;


import com.zhuling.system.Constant;

/**
 * 数据库工厂操作
 *
 * @author zhuling
 */
public class DBFactory {
    /**
     * 查询_tocmat连接池
     *
     * @return ISelectDataBase
     */
    public static ISelectDataBase pool_read() {
        return pool_read(Constant.DB_READ_LIKN_NAME);
    }

    /**
     * 更新_tocmat连接池
     *
     * @return IUpdataDataBase
     */
    public static IUpdataDataBase pool_write() {
        return pool_write(Constant.DB_WRITE_LIKN_NAME);
    }

    public static ISelectDataBase pool_read(String dbName) {
        return new SelectDataBase(dbName);
    }

    public static IUpdataDataBase pool_write(String dbName) {
        return new UpdataDataBase(dbName);
    }
}
