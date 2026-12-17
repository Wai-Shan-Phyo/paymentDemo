package com.payment.system.bank;

import com.payment.system.pay.Paying;
import org.springframework.stereotype.Component;

@Component("KBZ")
public class KBZPay implements Paying {
    @Override
    public void pay() {
        System.out.println("Pay with KBZ");
    }
}
