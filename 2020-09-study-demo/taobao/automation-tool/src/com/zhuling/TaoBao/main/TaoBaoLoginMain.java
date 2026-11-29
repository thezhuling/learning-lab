package com.zhuling.TaoBao.main;

import com.zhuling.TaoBao.service.TaoBaoLoginService;

/**
 * @program: AutomationTool
 * @description:淘宝登录主函数入口￿
 * @author: Zhuling
 * @create: 2019-12-01 20:11
 */
public class TaoBaoLoginMain {
    public static void main(String[] args) {
        TaoBaoLoginService.getInstance().doTaoBaoLoginExec();
    }
}
