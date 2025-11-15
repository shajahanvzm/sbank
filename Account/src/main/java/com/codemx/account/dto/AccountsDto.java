package com.codemx.account.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AccountsDto {
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be 10 digits")
    @NotEmpty(message = "accountNumber can not be a nulll or empty")
    private Long accountNumber;
    @NotEmpty(message = "accountType can not be a nulll or empty")
    private String accountType;
    @NotEmpty(message = "branchAddress can not be a nulll or empty")
    private String branchAddress;
}
