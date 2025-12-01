
package com.example.shop.controller;
import com.example.shop.dto.CartRequest; import com.example.shop.service.CartService;
import jakarta.validation.Valid; import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/cart") @RequiredArgsConstructor
public class CartController {
    private final CartService service;
    @PostMapping("/total")
    public ResponseEntity<?> total(@Valid @RequestBody CartRequest req){
        long c=service.calculateTotalInCents(req);
        return ResponseEntity.ok("Total: €"+(c/100.0));
    }
}
