package com.dancingdolphin.dto;

import com.dancingdolphin.constant.PaymentProvider;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class CreatePaymentRequest {
    @NotBlank(message = "Success URL is required for redirection")
    private String successUrl;

    @NotBlank(message = "Cancel URL is required for redirection")
    private String cancelUrl;
    @NotNull(message = "Payment Provider is required.")
    private PaymentProvider provider;

    @NotEmpty(message = "Payment must include at least one line item")
    @Valid // Critical: This tells Spring to validate the objects inside the list
    private List<LineItem> lineItems;
}