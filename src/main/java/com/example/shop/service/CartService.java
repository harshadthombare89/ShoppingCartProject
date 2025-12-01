
package com.example.shop.service;
import com.example.shop.dto.CartRequest; import com.example.shop.model.*; import lombok.extern.slf4j.Slf4j; import org.springframework.stereotype.Service;
@Service @Slf4j
public class CartService {
    public long calculateTotalInCents(CartRequest r){
        boolean prof = r.getProfessionalClient()!=null;
        long total=0;
        for(CartItem i: r.getItems()){
            long p = price(prof, r.getProfessionalClient(), i.getProductType());
            total += p*100*i.getQuantity();
        }
        return total;
    }
    private long price(boolean prof, ProfessionalClient c, ProductType p){
        if(!prof){
            return switch(p){case HIGH_END_PHONE->1500;case MID_RANGE_PHONE->800;case LAPTOP->1200;};
        }
        if(c.getAnnualRevenue()>10_000_000){
            return switch(p){case HIGH_END_PHONE->1000;case MID_RANGE_PHONE->550;case LAPTOP->900;};
        }
        return switch(p){case HIGH_END_PHONE->1150;case MID_RANGE_PHONE->600;case LAPTOP->1000;};
    }
}
