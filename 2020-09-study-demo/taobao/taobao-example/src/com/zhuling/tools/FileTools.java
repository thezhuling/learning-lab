package com.zhuling.tools;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.Map;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-12-04 01:42
 */
public class FileTools {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    /**
     * 判断文件夹是否存在，并自动创建
     *
     * @param fileUrl  文件夹路径
     * @param isCreate 是否自动创建
     * @return true存在、false不存在
     */
    public static boolean isFolder(String fileUrl, boolean isCreate) {
        File file = new File(fileUrl);
        // 如果文件夹不存在则创建
        if (!file.exists() && !file.isDirectory()) {
            if (isCreate) {
                file.mkdirs();
            }
            return false;
        } else {
            return true;
        }
    }

    /**
     * Excel数据读取失败 删除临时文件
     *
     * @param file_path
     * @return
     */
    public static boolean removeTempFile(String file_path) {
        File file = new File(file_path);
        if (file.isFile() && file.exists()) {
            logger.info("读取文件异常，已删除该文件" + "\r\n");
            return file.delete();
        }
        return false;
    }

    /**
     * 文件上传
     * 成功返回文件上传的路径、失败返回""
     *
     * @param file
     * @param savePath
     * @param response_map
     * @return String
     */
    public static String uploadFile(MultipartFile file, StringBuilder savePath, Map<String, Object> response_map) {
        try {
            // 若该文件夹不存在则创建
            isFolder(savePath.toString(), true);
            // 添加时间至文件名，避免高并发时文件名称一致
            savePath.append(File.separator).append(file.getOriginalFilename()).insert(savePath.lastIndexOf("."), BasicsTools.getForDate("yyyyMMddHHmmSSS")).toString();
            // 文件上传
            File serverFile = new File(savePath.toString());
            file.transferTo(serverFile);
            return savePath.toString();
        } catch (Exception e) {
            logger.error("文件上传异常:" + e);
            response_map.put("code", "0");
            response_map.put("msg", "文件上传异常");
        }
        return "";
    }
}
