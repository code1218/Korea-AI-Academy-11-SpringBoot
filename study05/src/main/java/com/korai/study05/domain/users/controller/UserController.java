package com.korai.study05.domain.users.controller;

import com.korai.study05.domain.users.dto.CreateUserReq;
import com.korai.study05.global.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/users")
public class UserController {

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateUserReq createUserReq) {
        System.out.println(createUserReq);
        int newUserId = 101;
        return ResponseEntity.ok(ApiResponse.ok(newUserId));
    }

    @GetMapping
    public ResponseEntity<?> getUsers(@RequestParam int page, @RequestParam int rowCount) {
        System.out.println("페이지번호: " + page);
        System.out.println("행개수: " + rowCount);
        return ResponseEntity.ok(ApiResponse.ok(List.of()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable int id) {
        return ResponseEntity.ok(null);
    }
}
