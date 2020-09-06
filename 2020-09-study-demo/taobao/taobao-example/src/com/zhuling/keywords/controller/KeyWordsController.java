package com.zhuling.keywords.controller;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.keywords.service.KeyWordsService;
import com.zhuling.system.requestlog.annotation.RequestLog;
import com.zhuling.tools.BasicsTools;
import com.zhuling.tools.ExcelReaderUtil;
import com.zhuling.tools.FileTools;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.*;

/**
 * @program: SSM
 * @description: keyWordsController
 * @author: Zhuling
 * @create: 2019-12-03 19:54
 */
@Controller("keyWordsController")
@RequestMapping("keyWords")
public class KeyWordsController {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    @Resource
    private KeyWordsService keyWordsService;

    /**
     * 获取关键词与商品列表
     * @param param
     * @return JSONObject
     */
    @RequestMapping("getKeyWordsItemsList")
    @ResponseBody
    @RequestLog(methods = "getKeyWordsItemsList", module = "KeyWordsController")
    public JSONObject getKeyWordsItemsList(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            List<JSONObject> list = keyWordsService.getKeyWordsItemsList(param);
            if (list.size() > 0) {
                response.put("code", 1);
                response.put("msg", "success");
                response.put("count", list.get(0).getIntValue("num"));
                response.put("data", list);
            } else {
                response.put("code", 1);
                response.put("msg", "暂无数据");
            }
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常");
        }
        return response;
    }

    /**
     * 根据关键词ID删除关键词
     * @param param
     * @return
     */
    @RequestMapping("removeKeyWords")
    @ResponseBody
    @RequestLog(methods = "removeKeyWords", module = "KeyWordsController")
    public JSONObject removeKeyWords(@RequestBody JSONObject param) {
        JSONObject response = new JSONObject();
        try {
            keyWordsService.removeKeyWords(param);
            response.put("code", 1);
            response.put("msg", "success");
        } catch (Exception e) {
            logger.error(e);
            response.put("code", 0);
            response.put("msg", "系统异常");
        }
        return response;
    }

    /**
     * 文件上传至服务器（读取Excel数据保存至数据库）
     *
     * @param request
     * @param file
     * @return
     */
    @RequestMapping(value = "uploadFile", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> uploadFileHandler(HttpServletRequest request, MultipartFile file) {
        Map<String, Object> response_map = new HashMap<>();
        String file_path = "";
        // 获取服务器根路径
        StringBuilder savePath = new StringBuilder(request.getServletContext().getRealPath(File.separator));
        // 拼接上传文件的位置
        savePath.append("WEB-INF").append(File.separator).append("Excels").append(File.separator).append("upload").append(BasicsTools.getForDate("yyyyMMdd"));
        // 文件上传
        file_path = FileTools.uploadFile(file, savePath, response_map);
        // 判断文件是否上传成功
        if ("".equals(file_path)) return response_map;
        // 读取文件封装数据
        ArrayList<ArrayList<JSONObject>> list = ExcelReaderUtil.getInstance().readExcel(file_path, response_map);
        if (list == null) return response_map;
        try {
            // 数据入库开始时间
            Long startTime = new Date().getTime();
            keyWordsService.insertKeyWordsList(list);
            // 数据入库结束时间
            Long endTime = new Date().getTime();
            Long times = endTime - startTime;
            logger.info("-----数据入库执行时间-----:" + times + "\r\n");
            response_map.put("code", "1");
            response_map.put("msg", "操作成功!");
            return response_map;
        } catch (Exception e) {
            logger.error("录入数据异常:" + e);
            response_map.put("code", "0");
            response_map.put("msg", "录入数据异常!");
            // 若数据入库失败 删除本次上传文件
            FileTools.removeTempFile(file_path);
        }
        return response_map;
    }
}
