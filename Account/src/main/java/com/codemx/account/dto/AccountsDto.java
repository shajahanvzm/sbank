package com.codemx.account.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(

        name = "Accounts",
        description = "Schema to hold Accounts information"
)
public class AccountsDto {
    @Schema(
            description = "Account number of the customer"
    )
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be 10 digits")
    @NotEmpty(message = "accountNumber can not be a nulll or empty")
    private Long accountNumber;

    @Schema(
            description = "Account type of the customer",
            example = "SAVINGS"
    )
    @NotEmpty(message = "accountType can not be a nulll or empty")
    private String accountType;

    @Schema(
            description = "Branch Address of the customer"
    )
    @NotEmpty(message = "branchAddress can not be a nulll or empty")
    private String branchAddress;
}
