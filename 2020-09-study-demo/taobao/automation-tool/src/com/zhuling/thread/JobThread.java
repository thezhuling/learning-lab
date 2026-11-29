package com.zhuling.thread;

import com.zhuling.thread.listener.JobThreadListener;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-01 20:39
 */
public abstract class JobThread extends Thread {
    private Object key;
    private JobThreadListener listener;

    public void setKey(Object key) {
        this.key = key;
    }

    public Object getKey() {
        return this.key;
    }

    public void setListener(JobThreadListener listener) {
        this.listener = listener;
    }

    public JobThreadListener getListener() {
        return this.listener;
    }

    public abstract void execute();

    @Override
    public void run() {
        execute();
        if (this.listener != null) {
            this.listener.jobFinished(this.key);
        }
    }
}
