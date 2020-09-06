package com.zhuling.TaoBao.main;

import com.zhuling.TaoBao.service.TaoBaoQuoteKeyWordsService;

/**
 * @program: AutomationTool
 * @description:
 * @author: Zhuling
 * @create: 2019-12-09 03:38
 */
public class TaoBaoQuoteKeyWordsMain {
    public static void main(String[] args) {
        TaoBaoQuoteKeyWordsService.getInstance().doTaoBaoQuoteKeyWordsExecute();
    }
}
