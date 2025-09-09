package edu.repo;

import edu.model.dto.response.CustomerOrderStatisticResponse;
import edu.model.entity.Order;
import edu.model.entity.OrderDetail;
import edu.model.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<OrderDetail> findByOrderId(Long orderId);
    OrderDetail save(OrderDetail orderDetail);
    @Query("SELECT o FROM Order o WHERE o.status = :status AND o.orderDate BETWEEN :start AND :end")
    List<Order> findCompletedOrdersInMonth(OrderStatus status, LocalDateTime start, LocalDateTime end);

    @Query("SELECT new edu.model.dto.response.CustomerOrderStatisticResponse(" +
                  "c.id, c.fullname, c.email, COUNT(o.id)) " +
                  "FROM Order o JOIN o.customer c " +
                  "GROUP BY c.id, c.fullname, c.email")
    List<CustomerOrderStatisticResponse> getCustomerOrderStatistics();
}
