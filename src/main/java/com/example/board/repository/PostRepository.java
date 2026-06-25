package com.example.board.repository;

import com.example.board.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    //삭제 안 된 게시글 목록(최신순)
    List<Post> findByIsDeleteFalseOrderByCreatedAtDesc();
}
