package com.finverse.dto;

import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferRequest {

    private String senderWalletNumber;

    private String receiverWalletNumber;

    private String currencyCode;

    private BigDecimal amount;

    private String description;
}
