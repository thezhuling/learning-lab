package com.zhuling.tools;

import com.alibaba.fastjson.JSONObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-04 16:43
 */
public class ExcelReaderUtil {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);
    //excel2003扩展名
    public static final String EXCEL03_EXTENSION = ".xls";
    //excel2007扩展名
    public static final String EXCEL07_EXTENSION = ".xlsx";

    private static ExcelReaderUtil instance;

    private ExcelReaderUtil() {

    }

    public static ExcelReaderUtil getInstance() {
        if (instance == null) {
            instance = new ExcelReaderUtil();
        }
        return instance;
    }


//        StringBuffer oneLineSb = new StringBuffer();
//        oneLineSb.append(filePath);
//        oneLineSb.append("--");
//        oneLineSb.append("sheet" + sheetIndex);
//        oneLineSb.append("::" + sheetName);//加上sheet名
//        oneLineSb.append("--");
//        oneLineSb.append("row" + curRow);
//        oneLineSb.append("::");
//        for (String cell : cellList) {
//            oneLineSb.append(cell.trim());
//            oneLineSb.append("|");
//        }
//        String oneLine = oneLineSb.toString();
//        if (oneLine.endsWith("|")) {
//            // 去除最后一个分隔符
//            oneLine = oneLine.substring(0, oneLine.lastIndexOf("|"));
//        }
//        System.out.println(oneLine);


    /**
     * 读取Excel
     *
     * @param file_path
     * @return
     */
    public ArrayList<ArrayList<JSONObject>> readExcel(String file_path, Map<String, Object> response_text) {
        // 发送的总行数
        int totalRows = 0;
        // 程序开始时间
        Long startTime = new Date().getTime();
        try {
            ExcelHandler excelHandler = new MyExcelHandler();
            if (file_path.endsWith(EXCEL03_EXTENSION)) { //处理excel2003文件
                ExcelXlSReader excelXls = new ExcelXlSReader(excelHandler, file_path);
                totalRows = excelXls.process();
            } else if (file_path.endsWith(EXCEL07_EXTENSION)) {//处理excel2007文件
                ExcelXlSXReader excelXlsxReader = new ExcelXlSXReader(excelHandler, file_path);
                totalRows = excelXlsxReader.process();
            } else {
                logger.error("文件格式错误，只支持xls或xlsx文件");
                response_text.put("code", 0);
                response_text.put("msg", "只支持xls或xlsx文件");
                return null;
            }
            ArrayList<ArrayList<JSONObject>> list = excelHandler.getDataForExcel();
            // 程序结束时间
            Long endTime = new Date().getTime();
            Long times = endTime - startTime;
            logger.info("--读取文件执行时间--:" + times + "\r\n");
            if (totalRows > 0 && list.size() > 0) {
                return list;
            } else {
                response_text.put("code", 0);
                response_text.put("msg", "未读取到文件中的内容!");
                FileTools.removeTempFile(file_path);
            }
        } catch (Exception e) {
            logger.error(ExceptionTool.getErrorInfo(e));
            response_text.put("code", 0);
            response_text.put("msg", "读取Excel文件异常");
            FileTools.removeTempFile(file_path);
        }
        return null;
    }
}
