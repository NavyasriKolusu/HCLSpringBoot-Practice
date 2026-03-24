package com.codespace.payment;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
@Primary
@Service("upiService")
public class UpiTransactionService implements PaymentService {

    @Override
    public void executeTransaction() {
        System.out.println("Transaction processed via UPI method.");
    }
}