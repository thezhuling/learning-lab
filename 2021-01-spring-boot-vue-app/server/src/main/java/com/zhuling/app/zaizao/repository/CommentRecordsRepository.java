package com.zhuling.app.zaizao.repository;

import com.zhuling.app.zaizao.dto.CommentRecordsDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @className: CommentRecordsRepository
 * @description: CommentRecordsRepository
 * @author: liuzh
 * @date: 2021/2/27
 **/
@Repository
public interface CommentRecordsRepository extends JpaRepository<CommentRecordsDTO,Integer> {
}
