
package com.example.shop.model;
import jakarta.persistence.Entity; import jakarta.validation.constraints.*; import lombok.*;
@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ProfessionalClient extends Client {
    @NotBlank private String companyName;
    private String intraCommunityVatNumber;
    @NotBlank private String businessRegistrationNumber;
    @Min(0) private long annualRevenue;
}
