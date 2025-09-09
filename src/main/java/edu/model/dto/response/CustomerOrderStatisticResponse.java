package edu.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerOrderStatisticResponse {
    private Long customerId;
    private String fullname;
    private String email;
    private Long orderCount;
}
