package com.zhuling.tools.dbMethod;

import com.sun.rowset.CachedRowSetImpl;
import net.sf.json.JSONObject;

import java.util.ArrayList;

/**
 * 接口说明： 数据库的基本操作接口
 * 
 * @author zhuling
 */
public interface ISelectDataBase {
	/**
	 * 接口说明： jdbc查询
	 * 
	 * @param sqlStr sql语句
	 * @return com.sun.rowset.CachedRowSetImp
	 */
	public CachedRowSetImpl executeQuery(String sqlStr);

	/**
	 * 接口说明： jdbc查询多个纪录
	 * 
	 * @param sqlStr
	 *            sql语句
	 * @return com.sun.rowset.CachedRowSetImp
	 */
	public ArrayList<JSONObject> executeQueryToJson(String sqlStr);
	
	/**
	 * 接口说明： jdbc查询一条数据
	 * @param sqlStr
	 * @return
	 */
	public JSONObject executeQueryToOneJson(String sqlStr) ;

}
