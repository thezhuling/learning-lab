package com.zhuling.thread.listener;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-01 20:42
 */
public interface JobThreadListener {
    public abstract void jobFinished(Object key);
}
