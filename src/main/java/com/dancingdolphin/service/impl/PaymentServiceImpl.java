package com.dancingdolphin.service.impl;

import com.dancingdolphin.dto.CreatePaymentRequest;
import com.dancingdolphin.dto.PaymentResponse;
import com.dancingdolphin.service.interfaces.PaymentGateway;
import com.dancingdolphin.service.interfaces.PaymentService;
import com.dancingdolphin.service.router.PaymentGatewayRouter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentGatewayRouter gatewayRouter;
    @Override
    public PaymentResponse createPayment(CreatePaymentRequest request) {
        log.info("Processing payment for provider: {}", request.getProvider());

        PaymentGateway gateway =
                gatewayRouter.getGateway(request.getProvider());

        if (gateway == null) {
            throw new RuntimeException(
                    "Unsupported payment provider: " + request.getProvider()
            );
        }

        return gateway.createPayment(request);
    }
}
