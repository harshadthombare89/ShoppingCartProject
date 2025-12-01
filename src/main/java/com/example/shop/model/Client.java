
package com.example.shop.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.Data;
@Data @MappedSuperclass
public abstract class Client {
    @Id @NotBlank private String clientId;
}
