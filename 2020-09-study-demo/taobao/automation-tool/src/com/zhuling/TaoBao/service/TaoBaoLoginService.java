package com.zhuling.TaoBao.service;

import com.zhuling.TaoBao.dao.TaoBaoLoginExecThreadDao;
import com.zhuling.TaoBao.dao.TaoBaoLoginThreadDao;
import com.zhuling.service.IDbObjectReciver;
import com.zhuling.service.IExecFinish;
import com.zhuling.thread.pool.ThreadPoolManager;
import net.sf.json.JSONObject;
import org.apache.log4j.Logger;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-01 20:19
 */
public class TaoBaoLoginService implements IDbObjectReciver, IExecFinish {
    private static TaoBaoLoginService instance;
    private static Logger logger = Logger.getLogger(TaoBaoLoginService.class);
    private ConcurrentHashMap<Object, JSONObject> waitMap = new ConcurrentHashMap<>();//缓冲任务池
    private ConcurrentHashMap<Object, Object> execMap = new ConcurrentHashMap<>();//执行任务池
    private ArrayList<Object> delList = new ArrayList<>();
    private static final int WAIT_MAP_MAX = 100;//等待任务最大数量

    public static TaoBaoLoginService getInstance() {
        if (instance == null) {
            instance = new TaoBaoLoginService();
        }
        return instance;
    }

    public void doTaoBaoLoginExec() {
        TaoBaoLoginThreadDao taoBaoLoginThreadDao = new TaoBaoLoginThreadDao();
        taoBaoLoginThreadDao.setDbObjectReciver(this);
        ThreadPoolManager.getInstance().addJobThread("TaoBaoLoginService", taoBaoLoginThreadDao);
    }


    @Override
    public void dataRecived(Object object) {
        ArrayList<Object> list = (ArrayList<Object>) object;
        for (Object o : list) {
            JSONObject login = (JSONObject) o;
            if (waitMap.size() < WAIT_MAP_MAX && !waitMap.containsKey(login.getString("taobao_account_id"))) {
                waitMap.put(login.getString("taobao_account_id"), login);
            }
        }

        Iterator<Map.Entry<Object, JSONObject>> iterator = waitMap.entrySet().iterator();
        while (iterator.hasNext()) {

            Map.Entry<Object, JSONObject> entry = iterator.next();

            if (!execMap.containsKey(entry.getKey())) {
                logger.info("查询到,数据同步处理线程，开始添加，id为" + entry.getKey());
                execMap.put(entry.getKey(), entry.getValue());

                // 添加服务器访问线程
                TaoBaoLoginExecThreadDao taoBaoLoginExecThreadDao = new TaoBaoLoginExecThreadDao(entry.getValue());
                taoBaoLoginExecThreadDao.setExecFinish(this);
                ThreadPoolManager.getInstance().addJobThread(entry.getKey(), taoBaoLoginExecThreadDao);

                logger.info("id为" + entry.getKey() + "的处理线程添加成功");
                iterator.remove();
            }
        }

        synchronized (delList) {
            for (Object key : delList) {
                waitMap.remove(key);
                execMap.remove(key);
            }

            if (delList.size() != 0 && !checkConatinsKey()) {
                delList = new ArrayList<>();
            }
        }
    }

    private boolean checkConatinsKey() {
        for (Object key : delList) {
            if (waitMap.contains(key)) {
                return true;
            }
            if (execMap.contains(key)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void execDone(Object key) {
        synchronized (delList) {
            if (!delList.contains(key)) {
                delList.add(key);
            }
        }
    }
}
