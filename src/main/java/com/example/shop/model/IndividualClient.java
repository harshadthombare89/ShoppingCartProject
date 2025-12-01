
package com.example.shop.model;
import jakarta.persistence.Entity; import jakarta.validation.constraints.*; import lombok.*;
@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class IndividualClient extends Client {
    @NotBlank private String firstName;
    @NotBlank private String lastName;
}
