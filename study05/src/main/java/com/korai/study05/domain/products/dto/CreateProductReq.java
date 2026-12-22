package com.korai.study05.domain.products.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductReq {
    private String productName;
    private String quantity;
    private String price;
}
