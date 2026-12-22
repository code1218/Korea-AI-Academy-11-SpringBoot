package com.korai.study05.domain.products.controller;

import com.korai.study05.domain.products.dto.CreateProductReq;
import com.korai.study05.global.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {

    @PostMapping
    public ResponseEntity<ApiResponse<?>> create(@RequestBody CreateProductReq createProductReq) {
        System.out.println(createProductReq);
        return ResponseEntity.ok(ApiResponse.ok());
    }

}
