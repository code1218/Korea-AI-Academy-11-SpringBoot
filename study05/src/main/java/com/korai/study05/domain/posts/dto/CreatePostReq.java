package com.korai.study05.domain.posts.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.naming.EjbRef;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePostReq {
    @Min(value = 1, message = "내가 직접 적은 1이상")
    private int userId;
    @Pattern(regexp = "^.{2,}$", message = "2자이상의 모든 글자로 구성")
    private String title;
    @Pattern(regexp = "^.{2,}$", message = "2자이상의 모든 글자로 구성")
    private String content;
}
