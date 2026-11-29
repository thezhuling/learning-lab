package com.zhuling.TaoDaXiang.main;

import com.zhuling.TaoDaXiang.service.TaoDaXiangQuoteKeyWordsService;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-10 01:30
 */
public class TaoDaXiangQuoteKeyWordsMain {
    public static void main(String[] args) {
        TaoDaXiangQuoteKeyWordsService.getInstance().doTaoDaXiangQuoteKeyWordsExecute();
    }
}
