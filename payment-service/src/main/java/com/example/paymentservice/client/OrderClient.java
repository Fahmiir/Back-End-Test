package com.example.paymentservice.client;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OrderClient {

    @Value("${app.order.url}")
    String url;

    RestTemplate rt = new RestTemplate();

    public void update(String orderId, String status){
        rt.postForObject(
                url+"/internal/orders/payment-result?orderId="+orderId+"&status="+status,
                null,
                Void.class
        );
    }

}
