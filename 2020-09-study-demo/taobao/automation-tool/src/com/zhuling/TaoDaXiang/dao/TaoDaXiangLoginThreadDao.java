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
 * @create: 2019-12-10 01:52
 */
public class TaoDaXiangLoginThreadDao extends JobThread {
    private Logger logger = Logger.getLogger(TaoDaXiangLoginThreadDao.class);
    public IDbObjectReciver dbObjectReciver;

    public void setDbObjectReciver(IDbObjectReciver dbObjectReciver) {
        this.dbObjectReciver = dbObjectReciver;
    }

    @Override
    public void execute() {
        while (true) {
            try {
                String sql = "call " + Constant.DB_READ_LIKN_NAME + ".getTaoBaoLoginTask()" + "closeLog";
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
