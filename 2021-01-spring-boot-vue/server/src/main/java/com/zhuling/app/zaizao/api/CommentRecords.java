package com.zhuling.app.zaizao.api;

import com.zhuling.app.system.util.ApiResponse;
import com.zhuling.app.zaizao.dto.CommentRecordsDTO;
import com.zhuling.app.zaizao.service.CommentRecordsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.mail.MessagingException;
import java.time.LocalDateTime;

/**
 * @className: CommentRecords
 * @description: 留言预约记录
 * @author: liuzh
 * @date: 2021/2/27
 **/
@RestController
@RequestMapping("/api/comment-records")
@Slf4j
public class CommentRecords {

    @Resource
    private CommentRecordsService commentRecordsService;

    @Resource
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;

    @CrossOrigin
    @PostMapping("publish")
    public ApiResponse<CommentRecordsDTO> publishCommentRecord(@RequestBody CommentRecordsDTO commentRecordsDTO) {
        ApiResponse<CommentRecordsDTO> response = new ApiResponse<>();
        commentRecordsDTO.setCreateDate(LocalDateTime.now());

        threadPoolTaskExecutor.submit(() -> {
            try {
                commentRecordsService.sendReservationEmail(commentRecordsDTO);
            } catch (MessagingException e) {
                e.printStackTrace();
                log.error("邮件发送系统异常:{}", e.getMessage());
                commentRecordsDTO.setRemark("邮件发送失败:" + e.getMessage());
            }
            commentRecordsService.saveCommentRecord(commentRecordsDTO);
        });
        return response.success();
    }
}
