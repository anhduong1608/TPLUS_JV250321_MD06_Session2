package edu.model.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderDetailRequest {
    private Long orderId;
    private Long productId;
    private int quantity;
}
