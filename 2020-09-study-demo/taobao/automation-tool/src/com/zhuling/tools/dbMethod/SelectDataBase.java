package com.zhuling.tools.dbMethod;

import com.sun.rowset.CachedRowSetImpl;
import com.zhuling.tools.ExceptionTools;
import com.zhuling.tools.connection.PoolOperation;
import net.sf.json.JSONObject;
import org.apache.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;

/**
 * 实现：数据库的基本操作
 *
 * @author zhuling
 */
public class SelectDataBase implements ISelectDataBase {
    private Logger logger = Logger.getLogger(SelectDataBase.class);
    private Statement stmt = null;
    private Connection conn;

    public SelectDataBase(String dbName) {
        conn = PoolOperation.getConnByPool(dbName);
    }

    public CachedRowSetImpl executeQuery(String sqlStr) {
        logger.info(sqlStr);
        if (!sqlStr.equals("")) {
            ResultSet rs = null;
            CachedRowSetImpl crs = null;
            try {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(sqlStr);
                crs = new CachedRowSetImpl();
                crs.populate(rs);
            } catch (SQLException SQLE) {
                crs = null;
                logger.error(ExceptionTools.getErrorInfo(SQLE));
            } finally {
                closeStatement();
                closeConnection();
            }
            return crs;
        } else {
            logger.error("sql不能为空");
            return null;
        }
    }

    public ArrayList<JSONObject> executeQueryToJson(String sqlStr) {
        return executeQueryData(sqlStr);
    }

    public JSONObject executeQueryToOneJson(String sqlStr) {
        ArrayList<JSONObject> data = executeQueryData(sqlStr);
        if (data.size() == 0) {
            return null;
        } else {
            return data.get(0);
        }
    }

    private ArrayList<JSONObject> executeQueryData(String sqlStr) {
        if (sqlStr.contains("closeLog")) {
            sqlStr = sqlStr.replace("closeLog", "");
        } else {
            logger.info(sqlStr);
        }

        ArrayList<JSONObject> list = new ArrayList<JSONObject>();
        if (!sqlStr.equals("")) {
            ResultSet rs = null;
            try {
                stmt = conn.createStatement();
                rs = stmt.executeQuery(sqlStr);
                ResultSetMetaData rsmd = rs.getMetaData();
                while (rs.next()) {
                    JSONObject valueMap = new JSONObject();
                    for (int i = 0; i < rsmd.getColumnCount(); i++) {
                        valueMap.put(rsmd.getColumnName(i + 1), rs.getString(i + 1));
                    }
                    list.add(valueMap);
                }
            } catch (SQLException SQLE) {
                logger.error(ExceptionTools.getErrorInfo(SQLE));
            } finally {
                closeStatement();
                closeConnection();
            }
        } else {
            logger.error("sql不能为空");
        }
        return list;
    }

    private void closeStatement() {
        if (this.stmt != null) {
            try {
                this.stmt.close();
            } catch (SQLException e) {
                logger.error(ExceptionTools.getErrorInfo(e));
            }
        }
    }

    private void closeConnection() {
        if (this.conn != null) {
            try {
                this.conn.close();
            } catch (SQLException e) {
                logger.error(ExceptionTools.getErrorInfo(e));
            }
        }
    }
}
