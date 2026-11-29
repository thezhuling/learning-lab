package com.zhuling.TaoDaXiang.dao;

import com.zhuling.service.IDbObjectReciver;
import com.zhuling.system.Constant;
import com.zhuling.thread.JobThread;
import com.zhuling.tools.ExceptionTools;
import com.zhuling.tools.dbMethod.DBFactory;
import net.sf.json.JSONObject;
import org.apache.log4j.Logger;

import java.util.ArrayList;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-10 01:35
 */
public class TaoDaXiangQuoteKeyWordsDao extends JobThread {

    private static Logger logger = Logger.getLogger(TaoDaXiangQuoteKeyWordsDao.class);
    public IDbObjectReciver dbObjectReciver;

    public void setDbObjectReciver(IDbObjectReciver dbObjectReciver) {
        this.dbObjectReciver = dbObjectReciver;
    }

    @Override
    public void execute() {
        while (true) {
            try {
                // 任务类型:key_words_type:0 查询的条数:page_size:5
                String sql = "call " + Constant.DB_READ_LIKN_NAME + ".getKeyWordsTask(0, 5)" + "closeLog";
                ArrayList<JSONObject> list = DBFactory.pool_read().executeQueryToJson(sql);
                if (dbObjectReciver != null) {
                    dbObjectReciver.dataRecived(list);
                }
            } catch (Exception e) {
                logger.error(ExceptionTools.getErrorInfo(e));
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                logger.error(ExceptionTools.getErrorInfo(e));
            }
        }
    }
}
