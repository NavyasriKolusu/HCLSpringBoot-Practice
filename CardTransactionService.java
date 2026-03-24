package com.codespace.payment;

import org.springframework.stereotype.Service;

@Service("card")
public class CardTransactionService implements PaymentService{
    @Override
    public void executeTransaction(){
        System.out.println("card payment is done.");
    }

}