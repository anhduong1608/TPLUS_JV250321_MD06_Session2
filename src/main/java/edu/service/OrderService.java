package edu.service;

import edu.model.entity.Order;
import edu.model.entity.OrderDetail;

import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order save(Order order);
    List<Order> findAll();
    List<OrderDetail> findByOrderId(Long orderId);
    OrderDetail save(OrderDetail orderDetail);

}
