package com.zhuling.tools.dbMethod;

import net.sf.json.JSONObject;

import java.util.ArrayList;

/**
 * 接口说明： 数据库的基本操作接口
 * 
 * @author zhuling
 */
public interface IUpdataDataBase {

	/**
	 * 接口说明： 插入json入库
	 * 
	 * @param tableName
	 * @param json
	 * @return boolean
	 */
	public boolean insertJson(String tableName, JSONObject json);
	
	/**
	 * 接口说明： 插入json入库并返回id
	 * 
	 * @param tableName
	 * @param json
	 * @return int
	 */
	public int insertJsonToId(String tableName, JSONObject json);

	/**
	 * 接口说明： 执行更新 容器中的updataWhereInfo代表where条件
	 * @param tableName
	 * @param data
	 * @return boolean
	 */
	public boolean upDateMap(String tableName, JSONObject data);

	/**
	 * 接口说明： 执行更新 容器中的updataWhereInfo代表where条件
	 * @param tableName
	 * @param data
	 * @return int
	 */
	public int upDateMapToId(String tableName, JSONObject data);
	/**
	 * 接口说明： 执行更新并返回id
	 * 
	 * @param sqlStr  执行更新sql语句
	 * @return int
	 */
	public int upDataToId(String sqlStr);
	
	/**
	 * 接口说明： 执行更新
	 * 
	 * @param sqlStr  执行更新sql语句
	 * @return java.long.boolean
	 */
	public boolean upDate(String sqlStr);
	
	/**
	 * 接口说明： 执行事务处理 主要针对操作多张表进行编写的,更新过程正出现异常数据回滚
	 * 
	 * @param sqlArray java.util.ArrayList(多条sql语句)
	 * @return java.long.boolean
	 */
	public boolean handleTransaction(ArrayList<String> sqlArray);

	/**
	 * 接口说明： 执行事务处理 主要针对操作多张表进行编写的,更新过程正出现异常数据回滚，并返回更新id
	 * @param tableName
	 * @param datas
	 * @return boolean
	 */
	public boolean handleTransaction(String tableName, ArrayList<JSONObject> datas);
	
	/**
	 * 接口说明： 执行事务处理 主要针对操作多张表进行编写的,更新过程正出现异常数据回滚，并返回更新id
	 * @param tableName
	 * @param datas
	 * @return ArrayList<Integer>
	 */
	public ArrayList<Integer> insertTransactionToIds(String tableName, ArrayList<JSONObject> datas);
}
