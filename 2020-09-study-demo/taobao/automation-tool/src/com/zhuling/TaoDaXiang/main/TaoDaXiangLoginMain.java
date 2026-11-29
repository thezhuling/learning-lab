package com.zhuling.TaoDaXiang.main;

import com.zhuling.TaoDaXiang.service.TaoDaXiangLoginService;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-10 01:47
 */
public class TaoDaXiangLoginMain {
    public static void main(String[] args) {
        TaoDaXiangLoginService.getInstance().doTaoDaXiangLoginExec();
    }
}
