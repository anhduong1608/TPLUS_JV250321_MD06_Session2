package edu.service.imp;

import edu.model.dto.response.CustomerOrderStatisticResponse;
import edu.model.entity.Order;
import edu.model.entity.OrderDetail;
import edu.model.entity.OrderStatus;
import edu.repo.OrderRepository;

import edu.service.OrderService;
import edu.service.StatisticService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticServiceImpl implements StatisticService {


    @Autowired
    OrderService orderService;
    OrderRepository orderRepository;

    @Override
    public Double getRevenueThisMonth() {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.withDayOfMonth(1).atStartOfDay(); // ngày đầu tháng
        LocalDateTime end = today.plusMonths(1).withDayOfMonth(1).atStartOfDay(); // ngày đầu tháng sau

        List<Order> completedOrders = orderRepository.findCompletedOrdersInMonth(OrderStatus.COMPLETED, start, end);

        return completedOrders.stream()
                .flatMap(order -> order.getDetails().stream())
                .mapToDouble(detail -> detail.getPrice() * detail.getQuantity())
                .sum();
    }

    @Override
    public List<CustomerOrderStatisticResponse> getCustomerOrderStatistics() {
        return orderRepository.getCustomerOrderStatistics();
    }
}
