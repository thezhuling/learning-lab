package com.zhuling.app.zaizao.service;

import com.zhuling.app.system.util.EmailMessageUtil;
import com.zhuling.app.zaizao.config.Const;
import com.zhuling.app.zaizao.dto.CommentRecordsDTO;
import com.zhuling.app.zaizao.repository.CommentRecordsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.mail.MessagingException;

/**
 * @className: CommentRecordsService
 * @description: 留言预约记录
 * @author: liuzh
 * @date: 2021/2/27
 **/
@Service
@Slf4j
public class CommentRecordsService {

    @Resource
    private EmailService emailService;

    @Resource
    private CommentRecordsRepository commentRecordsRepository;


    @Transactional
    public void saveCommentRecord(CommentRecordsDTO commentRecordsDTO) {
        commentRecordsRepository.save(commentRecordsDTO);
    }

    public void sendReservationEmail(CommentRecordsDTO commentRecordsDTO) throws MessagingException {
        emailService.sendHtmlMail(Const.EMAIL_TO_ZAIZAO,
                commentRecordsDTO.getName() + Const.EMAIL_SUBJECT,
                EmailMessageUtil.commentEmailTemplate1001(commentRecordsDTO));
    }
}
