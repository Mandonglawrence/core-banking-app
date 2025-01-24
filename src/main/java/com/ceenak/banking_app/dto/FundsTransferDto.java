
package com.ceenak.banking_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FundsTransferDto {
    private String senderAccountNumber;  // Account number of the sender
    private String receiverAccountNumber;  // Account number of the receiver
    private Double transferAmount;  // Amount to transfer
    private String currency;  // Optional: Currency in which the transfer is happening (e.g., USD, EUR)
    private String transferDate;  // Optional: Date of the transfer (in ISO format, for example)
    private String description;  // Optional: A description or note about the transfer (e.g., "Payment for invoice #123")
}

