
package com.ecommerce.payment.dto;

import com.ecommerce.payment.entity.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {

    @NotNull
    @Positive
    private Long orderId;

    @NotNull
    private PaymentMethod paymentMethod;
}
