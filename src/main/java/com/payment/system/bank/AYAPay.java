package com.payment.system.bank;

import com.payment.system.pay.Paying;
import org.springframework.stereotype.Component;

@Component("AYA")
public class AYAPay  implements Paying {
    @Override
    public void pay() {
        System.out.println("AYAPay");
    }
}
