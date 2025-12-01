
package com.example.shop.model;
import jakarta.validation.constraints.*; import lombok.*;
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CartItem {
    @NotNull private ProductType productType;
    @Min(1) private int quantity;
}
