package edu.controller;

import edu.model.dto.response.ApiDataResponse;
import edu.service.StatisticService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/statistics")
@RequiredArgsConstructor
public class StatisticController {

    private final StatisticService statisticService;

    @GetMapping("/revenue-this-month")
    public ResponseEntity<ApiDataResponse<Double>> getRevenueThisMonth() {
        Double revenue = statisticService.getRevenueThisMonth();
        return ResponseEntity.ok(
                new ApiDataResponse<>(true,
                        "Tổng doanh thu tháng này (COMPLETED orders)",
                        revenue,
                        HttpStatus.OK)
        );
    }
}
