package com.zhuling.thread.pool;

import com.zhuling.system.Constant;
import com.zhuling.thread.JobThread;
import com.zhuling.thread.listener.JobThreadListener;
import org.apache.log4j.Logger;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-01 20:46
 */
public class ThreadPoolManager implements JobThreadListener {
    private Logger logger = Logger.getLogger(ThreadPoolManager.class);
    private static ThreadPoolManager instance;
    private ConcurrentHashMap<Object, JobThread> poolMap = new ConcurrentHashMap<>();
    private Queue<JobThread> cacheQueue = new LinkedList<>();

    public static ThreadPoolManager getInstance() {
        if (instance == null) {
            instance = new ThreadPoolManager();
        }
        return instance;
    }

    /**
     * 添加线程任务
     *
     * @param key
     * @param thread
     */
    public synchronized void addJobThread(Object key, JobThread thread) {

        thread.setKey(key);

        if (poolMap.size() < Constant.THREAD_MAX) {
            poolMap.put(key, thread);
            thread.setListener(this);
            thread.start();
        } else {
            cacheQueue.add(thread);
            logger.info("序列中任务挤压数量" + cacheQueue.size());
        }

    }


    /**
     * 移除线程任务
     *
     * @param key
     */
    public synchronized void removeJobThread(Object key) {

        poolMap.remove(key);
        if (cacheQueue.size() > 0) {
            while (poolMap.size() < Constant.THREAD_MAX) {

                JobThread jobThread = cacheQueue.poll();
                if (jobThread != null) {
                    addJobThread(jobThread.getKey(), jobThread);
                }
            }
        }

    }

    @Override
    public void jobFinished(Object key) {
        removeJobThread(key);
    }
}
