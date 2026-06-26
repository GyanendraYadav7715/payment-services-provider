package com.dancingdolphin.service.router;

import com.dancingdolphin.constant.PaymentProvider;
import com.dancingdolphin.service.interfaces.PaymentGateway;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PaymentGatewayRouter {
    private final Map<PaymentProvider, PaymentGateway> gatewayMap;

    public PaymentGatewayRouter(List<PaymentGateway> gateways) {
        this.gatewayMap = gateways.stream()
                .collect(Collectors.toMap(
                        PaymentGateway::getProvider,
                        g -> g
                ));
    }

    public PaymentGateway getGateway(PaymentProvider provider) {
        return gatewayMap.get(provider);
    }
}
