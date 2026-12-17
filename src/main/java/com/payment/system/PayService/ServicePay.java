package com.payment.system.PayService;

import com.payment.system.pay.Paying;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicePay {
  public final List<Paying> payservice;

  public ServicePay(List<Paying> payservice){
      this.payservice=payservice;
  }
  public void processAllPayment(){
      for (Paying pay : payservice){
           pay.pay();
      }
  }

}
