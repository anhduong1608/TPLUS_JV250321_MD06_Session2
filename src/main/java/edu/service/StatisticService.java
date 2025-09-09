package edu.service;

import edu.model.dto.response.CustomerOrderStatisticResponse;

import java.util.List;

public interface StatisticService {
    Double getRevenueThisMonth();  // có sẵn từ trước
    List<CustomerOrderStatisticResponse> getCustomerOrderStatistics();
}
