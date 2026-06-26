package com.dancingdolphin.controller;


import com.dancingdolphin.dto.CreatePaymentRequest;
import com.dancingdolphin.dto.PaymentResponse;
import com.dancingdolphin.service.interfaces.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/checkout")
    public ResponseEntity<PaymentResponse> checkout(@RequestBody CreatePaymentRequest request) {
        log.info("Received payment request: {}", request);

        PaymentResponse response = paymentService.createPayment(request);

        return ResponseEntity.ok(response);
    }
}
