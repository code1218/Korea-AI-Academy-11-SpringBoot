package com.korai.study05.domain.posts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePostReq {
    private int userId;
    private String title;
    private String content;
}
