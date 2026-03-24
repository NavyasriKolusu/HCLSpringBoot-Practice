package com.codespace.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Qualifier("NetBanking")
@Service("NetBanking")

public class NetBanking implements PaymentService{
    @Value("${payment.money}")
    private int money;
    @Override
    public void executeTransaction(){
        System.out.println("Processed amount :"+money);
        System.out.println("Netbanking payment done");
    }
    
}
