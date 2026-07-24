package com.finverse.service;

import com.finverse.dto.TransferRequest;
import com.finverse.dto.TransferResponse;

public interface TransactionService {

    TransferResponse transfer(TransferRequest request);

}