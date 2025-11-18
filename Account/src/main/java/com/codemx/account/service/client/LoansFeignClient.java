package com.codemx.account.service.client;

import com.codemx.account.dto.LoansDto;
import jakarta.validation.constraints.Pattern;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="loan", fallback=LoansFallback.class)
public interface LoansFeignClient {

    @GetMapping("/fetch")
    public ResponseEntity<LoansDto> fetchLoanDetails(String mobileNumber);
}
