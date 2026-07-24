package com.finverse.dto;

import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferResponse {

    private String transactionReference;

    private BigDecimal amount;

    private String status;

    private String message;
}