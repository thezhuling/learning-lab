package com.zhuling.tools.dbMethod;

import com.zhuling.tools.BasicsTools;
import com.zhuling.tools.ExceptionTools;
import com.zhuling.tools.connection.PoolOperation;
import net.sf.json.JSONObject;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map.Entry;

/**
 * 实现：数据库的基本操作
 *
 * @author Juling
 */
public class UpdataDataBase implements IUpdataDataBase {
    private Logger logger = Logger.getLogger(UpdataDataBase.class);
    private Statement stmt = null;
    private Connection conn = null;

    public UpdataDataBase(String dbName) {
        conn = PoolOperation.getConnByPool(dbName);
    }

    public boolean insertJson(String tableName, JSONObject json) {
        return upDate(mapToSql(tableName, json, 0));
    }

    public int insertJsonToId(String tableName, JSONObject json) {
        return upDataToId(mapToSql(tableName, json, 0));
    }


    public boolean upDateMap(String tableName, JSONObject data) {
        if (!data.optString("updataWhereInfo").equals("")) {
            return upDate(mapToSql(tableName, data, 1));
        } else {
            logger.error("MyHashMap[updataWhereInfo]value not a string.");
            return false;
        }
    }

    public int upDateMapToId(String tableName, JSONObject data) {
        if (!data.optString("updataWhereInfo").equals("")) {
            return upDataToId(mapToSql(tableName, data, 1));
        } else {
            logger.error("MyHashMap[updataWhereInfo]value not a string.");
            return -1;
        }
    }

    public int upDataToId(String sqlStr) {
        logger.info(sqlStr);
        int result = -1;
        if (!StringUtils.isEmpty(sqlStr)) {
            try {
                stmt = conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
                int insertResult = stmt.executeUpdate(sqlStr, Statement.RETURN_GENERATED_KEYS);
                if (sqlStr.toUpperCase().startsWith("UPDATE")) {
                    result = insertResult;
                } else {
                    ResultSet rs = stmt.getGeneratedKeys();
                    if (rs.next()) {
                        result = rs.getInt(1);
                    }
                }
            } catch (SQLException SQLE) {
                logger.error(ExceptionTools.getErrorInfo(SQLE));
            } finally {
                closeStatement();
                closeConnection();
            }
            return result;
        } else {
            closeStatement();
            closeConnection();
            logger.error("sql不能为空");
            return result;
        }
    }

    public boolean upDate(String sqlStr) {
        logger.info(sqlStr);
        boolean result = false;
        if (!StringUtils.isEmpty(sqlStr)) {
            try {
                stmt = conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
                stmt.executeUpdate(sqlStr);
                result = true;
            } catch (SQLException e) {
                result = false;
                logger.error(ExceptionTools.getErrorInfo(e));
            } finally {
                closeStatement();
                closeConnection();
            }
            return result;
        } else {
            closeStatement();
            closeConnection();
            logger.error("sql不能为空");
            return result;
        }
    }

    public ArrayList<Integer> insertTransactionToIds(String tableName, ArrayList<JSONObject> datas) {
        ArrayList<Integer> ids = new ArrayList<Integer>();
        if (datas != null && datas.size() != 0) {
            try {
                stmt = conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
                conn.setAutoCommit(false);
                for (JSONObject data : datas) {
                    stmt.executeUpdate(mapToSql(tableName, data, 0), Statement.RETURN_GENERATED_KEYS);
                    ResultSet rs = stmt.getGeneratedKeys();
                    if (rs.next()) {
                        ids.add(rs.getInt(1));
                    }
                }
                conn.commit();
            } catch (SQLException SQLE) {
                try {
                    conn.rollback();
                    ids.clear();
                } catch (SQLException e) {
                    logger.error(ExceptionTools.getErrorInfo(e));
                }
                logger.error(ExceptionTools.getErrorInfo(SQLE));
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (Exception e) {
                    logger.error(ExceptionTools.getErrorInfo(e));
                }
                closeStatement();
                closeConnection();
            }
        } else {
            closeStatement();
            closeConnection();
            logger.error("没有可以更新的sql语句");
        }
        return ids;
    }

    public boolean handleTransaction(String tableName, ArrayList<JSONObject> datas) {
        boolean result = false;
        int AList = datas.size();
        if (datas != null && AList != 0) {
            try {
                stmt = conn.createStatement();
                conn.setAutoCommit(false);
                for (JSONObject data : datas) {
                    String sql = mapToSql(tableName, data, 0);
                    logger.info(String.valueOf(sql));
                    stmt.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
                }
                conn.commit();
                result = true;
            } catch (SQLException SQLE) {
                try {
                    conn.rollback();
                } catch (SQLException e) {
                    logger.error(ExceptionTools.getErrorInfo(e));
                }
                logger.error(ExceptionTools.getErrorInfo(SQLE));
                return result;
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (Exception e) {
                    logger.error(ExceptionTools.getErrorInfo(e));
                }
                closeStatement();
                closeConnection();
            }
            return result;
        } else {
            closeStatement();
            closeConnection();
            logger.error("没有可以更新的sql语句");
            return result;
        }
    }

    public boolean handleTransaction(ArrayList<String> sqlArray) {
        boolean result = false;
        if (sqlArray != null && sqlArray.size() != 0) {
            try {
                stmt = conn.createStatement();
                conn.setAutoCommit(false);
                for (int i = 0; i < sqlArray.size(); i++) {
                    logger.info(String.valueOf(sqlArray.get(i)));
                    stmt.executeUpdate(String.valueOf(sqlArray.get(i)));
                }
                conn.commit();
                result = true;
            } catch (SQLException SQLE) {
                try {
                    conn.rollback();
                } catch (SQLException e) {
                    logger.error(ExceptionTools.getErrorInfo(e));
                }
                logger.error(ExceptionTools.getErrorInfo(SQLE));
                result = false;
            } finally {
                try {
                    conn.setAutoCommit(true);
                } catch (Exception e) {
                    logger.error(ExceptionTools.getErrorInfo(e));
                }
                closeStatement();
                closeConnection();
            }
            return result;
        } else {
            closeStatement();
            closeConnection();
            logger.error("没有可以更新的sql语句");
            return result;
        }
    }

    private String mapToSql(String tableName, JSONObject data, int type) {
        Iterator<Entry<String, Object>> iterator = null;
        StringBuffer buffer = new StringBuffer();
        try {
            switch (type) {
                case 0:
                    StringBuffer colNames = new StringBuffer();
                    StringBuffer values = new StringBuffer();
                    iterator = data.entrySet().iterator();

                    while (iterator.hasNext()) {
                        Entry<String, Object> entry = iterator.next();
                        colNames.append(entry.getKey());
                        colNames.append(',');

                        String value = BasicsTools.toString(entry.getValue());

                        if (!value.contains("()")) {
                            values.append("'");
                        }
                        values.append(value);
                        if (!value.contains("()")) {
                            values.append("'");
                        }
                        values.append(',');
                    }

                    buffer.append("INSERT INTO ");

                    buffer.append(tableName);
                    buffer.append(" (");
                    buffer.append(colNames.toString().substring(0, colNames.toString().length() - 1));
                    buffer.append(") ");

                    buffer.append("VALUES");
                    buffer.append(" (");
                    buffer.append(values.toString().substring(0, values.toString().length() - 1));
                    buffer.append(") ");
                    break;
                case 1:
                    String updataWhereInfo = data.optString("updataWhereInfo");
                    data.remove("updataWhereInfo");

                    buffer.append("UPDATE ");
                    buffer.append(tableName);
                    buffer.append(" SET ");

                    iterator = data.entrySet().iterator();
                    String upsql = "";
                    while (iterator.hasNext()) {
                        Entry<String, Object> entry = iterator.next();
                        try {
                            upsql += entry.getKey() + "=" + "'" + BasicsTools.toString(entry.getValue()) + "',";
                        } catch (Exception e) {
                            logger.error(ExceptionTools.getErrorInfo(e));
                        }
                    }
                    buffer.append(upsql.substring(0, upsql.length() - 1));
                    buffer.append(" WHERE " + updataWhereInfo);
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            logger.error(ExceptionTools.getErrorInfo(e));
        }
        //logger.debug(String.valueOf(buffer.toString()));
        return buffer.toString();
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
