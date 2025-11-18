package com.codemx.account.service.client;


import com.codemx.account.dto.CardsDto;
import jakarta.validation.constraints.Pattern;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
@FeignClient(name="cards", fallback=CardsFallback.class)
public interface CardsFeignClient {
    @GetMapping("/fetch")
    public ResponseEntity<CardsDto> fetchCardDetails(String mobileNumber);
}
