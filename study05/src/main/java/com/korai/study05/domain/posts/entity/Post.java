package com.korai.study05.domain.posts.entity;

import com.korai.study05.domain.posts.dto.PostResp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    private int postId;
    private int userId;
    private String title;
    private String content;
//    private LocalDateTime createdAt;

    public PostResp toPostResp() {
        return new PostResp(postId, userId, title, content);
    }
}











