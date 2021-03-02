package com.zhuling.app.zaizao.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @className: CommentRecordsDTO
 * @description: 留言预约记录
 * @author: liuzh
 * @date: 2021/2/27
 **/
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "comment_records")
public class CommentRecordsDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commentId;
    private String name;
    private String companyName;
    private String mobile;
    private String content;
    private String remark;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}
