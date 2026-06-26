package com.dancingdolphin.service.interfaces;

import com.dancingdolphin.constant.PaymentProvider;
import com.dancingdolphin.dto.CreatePaymentRequest;
import com.dancingdolphin.dto.PaymentResponse;

public interface PaymentGateway {
    PaymentProvider getProvider(); // 👈 key for selection

    PaymentResponse createPayment(CreatePaymentRequest request);
}
