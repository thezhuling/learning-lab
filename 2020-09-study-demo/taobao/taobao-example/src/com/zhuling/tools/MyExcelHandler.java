package com.zhuling.tools;

import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-06 02:04
 */
public class MyExcelHandler implements ExcelHandler {

    private ArrayList<ArrayList<JSONObject>> list = new ArrayList<>();

    private ArrayList<JSONObject> batch_list = new ArrayList<>();

    /**
     * 每获取一条记录，即打印
     * 在flume里每获取一条记录即发送，而不必缓存起来，可以大大减少内存的消耗，这里主要是针对flume读取大数据量excel来说的
     *
     * @param sheetName
     * @param sheetIndex
     * @param curRow
     * @param cellList
     */
    public void sendRows(String filePath, String sheetName, int sheetIndex, int curRow, List<String> cellList) {
        if (!"".equals(cellList.get(0))) {
            JSONObject keyWords_json = new JSONObject();
            keyWords_json.put("key_words_text", cellList.get(0));
            if (batch_list.size() > 0 && batch_list.size() % 3000 == 0) {
                list.add(batch_list);
                batch_list = new ArrayList<>();
            }
            batch_list.add(keyWords_json);
        }
    }

    @Override
    public <T> T getDataForExcel() {
        if (batch_list.size() > 0) list.add(batch_list);
        return (T) list;
    }
}
