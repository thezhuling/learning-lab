package com.zhuling.app.system.util;

import com.zhuling.app.zaizao.dto.CommentRecordsDTO;
import lombok.extern.slf4j.Slf4j;

import java.time.format.DateTimeFormatter;

/**
 * @className: EmailMessageUtil
 * @description: TODO
 * @author: liuzh
 * @date: 2021/2/28
 **/
@Slf4j
public class EmailMessageUtil {
    public static String commentEmailTemplate1001(CommentRecordsDTO commentRecordsDTO) {
        String emailText =
                " <html lang='en'>" +
                        " <head> " +
                        "    <meta http-equiv='content-type' content='text/html' charset='UTF-8'> " +
                        "    <title></title>" +
                        " </head> " +
                        " <body> " +
                        " <h4>你收到了一个新的预约!</h4> " +
                        " <div>" +
                        "    <p>预约人：<strong>" + commentRecordsDTO.getName() + "</strong></p> " +
                        "    <p>公司名称：<strong>" + commentRecordsDTO.getCompanyName() + "</strong></p> " +
                        "    <p>预约电话：<strong>" + commentRecordsDTO.getMobile() + "</strong></p> " +
                        "    <p>预约内容：<strong>" + commentRecordsDTO.getContent() + "</strong></p> " +
                        "    <p>预约时间：<strong>" + DateUtil.dateToStr(commentRecordsDTO.getCreateDate(), DateUtil.dateTimeFormatter) + "</strong></p> " +
                        "    <p>预约地址: <a href='http://127.0.0.1/index.html'>example.com</a></p> " +
                        " </div> " +
                        " </body> " +
                        " </html> ";
        return emailText;
    }
}
