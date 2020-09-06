package com.zhuling.tools;

import java.util.List;

/**
 * @program: SSM
 * @description: 读取Excel数据Handler
 * @author: Zhuling
 * @create: 2019-12-06 02:47
 */
public interface ExcelHandler {
    void sendRows(String filePath, String sheetName, int sheetIndex, int curRow, List<String> cellList);

    <T> T getDataForExcel();
}
