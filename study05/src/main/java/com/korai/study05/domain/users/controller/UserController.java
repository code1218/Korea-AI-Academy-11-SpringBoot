package com.korai.study05.domain.users.controller;

import com.korai.study05.domain.users.dto.CreateUserReq;
import com.korai.study05.domain.users.service.UserService;
import com.korai.study05.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateUserReq createUserReq) {
        System.out.println(createUserReq);
        return ResponseEntity.ok(ApiResponse.ok(userService.register(createUserReq)));
//        return ResponseEntity.ok().body(ApiResponse.ok(userService.register(createUserReq)));
    }

    @GetMapping
    public ResponseEntity<?> getUsers(@RequestParam int page, @RequestParam int size) {
        System.out.println("페이지번호: " + page);
        System.out.println("행개수: " + size);

        return ResponseEntity.ok(ApiResponse.ok(userService.getUsers(page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable int id) {
        return ResponseEntity.ok(null);
    }
}
