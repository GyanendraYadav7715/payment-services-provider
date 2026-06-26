package com.dancingdolphin.service.impl.stripe;

import com.dancingdolphin.constant.PaymentProvider;
import com.dancingdolphin.dto.CreatePaymentRequest;
import com.dancingdolphin.dto.PaymentResponse;
import com.dancingdolphin.service.interfaces.PaymentGateway;
import org.springframework.stereotype.Service;

@Service
public class StripePaymentGateway implements PaymentGateway {
    @Override
    public PaymentProvider getProvider() {
        return PaymentProvider.STRIPE;
    }

    @Override
    public PaymentResponse createPayment(CreatePaymentRequest request) {
        // ✅ Step 1: Validate incoming request

        // ✅ Step 2: Prepare HTTP request for Stripe

        // ✅ Step 3: Call Stripe API

        // ✅ Step 4: Process response (success + error handling centralized)

        // ✅ Step 5: Convert external response → internal response
        return null;
    }
}
