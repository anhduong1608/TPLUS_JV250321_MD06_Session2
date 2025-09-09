package edu.controller;

import edu.model.dto.response.ApiDataResponse;
import edu.model.dto.response.CustomerOrderStatisticResponse;
import edu.service.StatisticService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerStatisticController {

    private final StatisticService statisticService;

    @GetMapping("/orders-statistics")
    public ResponseEntity<ApiDataResponse<List<CustomerOrderStatisticResponse>>> getCustomerOrderStatistics() {
        List<CustomerOrderStatisticResponse> statistics = statisticService.getCustomerOrderStatistics();
        return ResponseEntity.ok(
                new ApiDataResponse<>(
                        true,
                        "Thống kê số lượng đơn hàng của từng khách hàng",
                        statistics,
                        HttpStatus.OK
                )
        );
    }
}
