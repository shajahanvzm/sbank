package com.codemx.account.controller.controller;

import com.codemx.account.dto.AccountsDto;
import com.codemx.account.dto.CustomerDto;
import com.codemx.account.dto.ErrorResponseDto;
import com.codemx.account.dto.ResponseDto;

import com.codemx.account.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/")
@AllArgsConstructor
@Validated
@Tag(
        name = "CRUD Rest API for Accounts in SBank application",
        description = "CRUD Rest API for Accounts in SBank application"
)
public class AccountsController {

    private  AccountService accountService;
@Operation(
        summary = "Create account rest api",
        description = "REST API to create new Customer and Account inside SBank"
)
@ApiResponse(
        responseCode = "201",
        description = "HTTP Status CREATED"
)
    @PostMapping("/v1/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
        accountService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(HttpStatus.CREATED.toString(),"Account is Created"));
    }
    @Operation(
            summary = "Create account rest api",
            description = "REST API to create new Customer and Account inside SBank"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status SUCCESS"
    )
    @GetMapping("/v1/fetch")
    public ResponseEntity<CustomerDto> fetchAccountDetails(@RequestParam @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits") String mobile) {
        CustomerDto customerDto = accountService.fecthAccountDetails(mobile);
        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }
    @Operation(
            summary = "Create account rest api",
            description = "REST API to create new Customer and Account inside SBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status SUCCESS"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status INTERNAL SERVER ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )}
    )
    @PutMapping("/v1/update")
    public ResponseEntity<ResponseDto> updateAccount(@Valid @RequestBody CustomerDto customerDto) {
        boolean update = accountService.updateAccount(customerDto);
        if (update) {
            return ResponseEntity.status(HttpStatus.OK).
                    body(new ResponseDto(HttpStatus.OK.toString(),"Account is Updated"));
        }else{
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(HttpStatus.INTERNAL_SERVER_ERROR.toString(),"Account is Not Updated"));
        }
    }
    @Operation(
            summary = "Create account rest api",
            description = "REST API to create new Customer and Account inside SBank"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status SUCCESS"
    )
    @DeleteMapping("/v1/delete")
    public ResponseEntity<ResponseDto> deleteAccount(@RequestParam
                                                         @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits") String mobile) {
        boolean delete = accountService.deleteAccount(mobile);
        if (delete) {
            return ResponseEntity.status(HttpStatus.OK).
                    body(new ResponseDto(HttpStatus.OK.toString(),"Account is Deleted"));

        }else{
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(HttpStatus.INTERNAL_SERVER_ERROR.toString(),"Account is Not Deleted"));
        }
    }
}
