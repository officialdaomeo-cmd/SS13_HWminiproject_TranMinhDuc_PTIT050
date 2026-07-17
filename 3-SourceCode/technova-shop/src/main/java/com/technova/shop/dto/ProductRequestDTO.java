package com.technova.shop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDTO {
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;

    @Positive(message = "Giá tiền phải lớn hơn 0")
    private Double price;

    @PositiveOrZero(message = "Số lượng tồn kho không được nhỏ hơn 0")
    private Integer stockQuantity;
}
