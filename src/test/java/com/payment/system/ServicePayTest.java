package com.payment.system;

import com.payment.system.PayService.ServicePay;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertFalse;
@SpringBootTest
public class ServicePayTest {
    @Autowired
    public ServicePay servicePay;
    @Test
    void process_all_payment(){
        //assertFalse(servicePay.payservice.isEmpty());
        servicePay.processAllPayment();
    }
}
