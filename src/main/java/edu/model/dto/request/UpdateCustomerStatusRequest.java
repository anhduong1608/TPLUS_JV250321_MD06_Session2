package edu.model.dto.request;

import edu.model.entity.CustomerStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCustomerStatusRequest {
    private CustomerStatus status;
}
