package com.korai.study05.domain.posts.controller;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import com.korai.study05.domain.posts.dto.PostResp;
import com.korai.study05.domain.posts.service.PostService;
import com.korai.study05.global.response.ApiResponse;
import com.korai.study05.global.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreatePostReq createPostReq) {
        System.out.println(createPostReq);
        return ResponseEntity.ok(ApiResponse.ok());
    }

    // 어떤 요청 -> 어떤 응답
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<PostResp>>> getPosts(@RequestParam int page, @RequestParam int size) {
        return ResponseEntity.ok(ApiResponse.ok(postService.getUsers(page, size)));
    }
}













