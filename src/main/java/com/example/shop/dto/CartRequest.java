
package com.example.shop.dto;
import com.example.shop.model.*; import jakarta.validation.Valid; import lombok.*; import java.util.List;
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CartRequest {
    @Valid private IndividualClient individualClient;
    @Valid private ProfessionalClient professionalClient;
    @Valid private List<CartItem> items;
}
