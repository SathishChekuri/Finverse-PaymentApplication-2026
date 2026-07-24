package com.finverse.service.impl;

import org.springframework.stereotype.Service;

import com.finverse.dto.TransferRequest;
import com.finverse.dto.TransferResponse;
import com.finverse.entity.Currency;
import com.finverse.entity.Wallet;
import com.finverse.enums.WalletStatus;
import com.finverse.repository.CurrencyRepository;
import com.finverse.repository.TransactionRepository;
import com.finverse.repository.WalletBalanceRepository;
import com.finverse.repository.WalletRepository;
import com.finverse.service.TransactionService;
import com.finverse.exception.InvalidTransactionException;
import com.finverse.exception.ResourceNotFoundException;
@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;
    private final WalletBalanceRepository walletBalanceRepository;
    private final CurrencyRepository currencyRepository;

    public TransactionServiceImpl(
            TransactionRepository transactionRepository,
            WalletRepository walletRepository,
            WalletBalanceRepository walletBalanceRepository,
            CurrencyRepository currencyRepository) {

        this.transactionRepository = transactionRepository;
        this.walletRepository = walletRepository;
        this.walletBalanceRepository = walletBalanceRepository;
        this.currencyRepository = currencyRepository;
    }

    @Override
    public TransferResponse transfer(TransferRequest request) {

        Wallet sender = walletRepository
                .findByWalletNumber(request.getSenderWalletNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sender Wallet Not Found"));
        if (sender.getWalletStatus() != WalletStatus.ACTIVE) {
            throw new InvalidTransactionException(
            "Sender wallet is not active");
         }
        Wallet receiver = walletRepository
                .findByWalletNumber(request.getReceiverWalletNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Receiver Wallet Not Found"));
              if (receiver.getWalletStatus() != WalletStatus.ACTIVE) {
              throw new InvalidTransactionException(
            "Receiver wallet is not active");
           }
           if(sender.getId().equals(receiver.getId())){
    throw new InvalidTransactionException(
            "Cannot transfer money to the same wallet");
     }
        Currency currency = currencyRepository
                .findByCurrencyCode(request.getCurrencyCode())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Currency Not Found"));

        return TransferResponse.builder()
                .transactionReference("TEMP")
                .amount(request.getAmount())
                .status("SUCCESS")
                .message("Wallets Found Successfully")
                .build();
    }
}