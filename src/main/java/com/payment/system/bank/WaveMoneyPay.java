package com.payment.system.bank;

import com.payment.system.pay.Paying;
import org.springframework.stereotype.Component;

@Component("WAVE")
public class WaveMoneyPay implements Paying {
    @Override
    public void pay() {
        System.out.println("WaveMoneyPay");
    }
}
