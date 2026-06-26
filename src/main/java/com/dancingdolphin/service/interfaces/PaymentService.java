package com.dancingdolphin.service.interfaces;

import com.dancingdolphin.dto.CreatePaymentRequest;
import com.dancingdolphin.dto.PaymentResponse;

public interface PaymentService {
    PaymentResponse createPayment(CreatePaymentRequest request);
}
