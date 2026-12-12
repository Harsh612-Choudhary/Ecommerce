package com.example.Ecommerce.payload;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CartItemDTO {
    private Long carItemtId;
    private CartDTO cart;
    private ProductDTO productDTO;
    private Integer quantity;
    private Double productPrice;
    private Double discount;
}
