package edu.controller;

import edu.model.dto.request.CreateOrderDetailRequest;
import edu.model.dto.request.CreateOrderRequest;
import edu.model.dto.response.ApiDataResponse;
import edu.model.entity.*;

import edu.repo.CustomerRepository;
import edu.repo.OrderRepository;
import edu.repo.ProductRepository;
import edu.service.CustomerService;
import edu.service.OrderService;
import edu.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    @Autowired
    CustomerService customerService;
    @Autowired
    ProductService productService;
    @Autowired
    OrderRepository orderRepository;

    // POST /orders
    @PostMapping
    public ResponseEntity<ApiDataResponse<Order>> createOrder(@RequestBody CreateOrderRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Order order = new Order();
        order.setCustomer(customer);

        List<OrderDetail> details = new ArrayList<>();
        for (CreateOrderRequest.OrderItemRequest item : request.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setProduct(product);
            detail.setQuantity(item.getQuantity());
            detail.setPrice(product.getPrice());
            details.add(detail);
        }
        order.setDetails(details);

        Order savedOrder = orderService.save(order);

        return ResponseEntity.ok(
                new ApiDataResponse<>(true,
                        "Tạo đơn hàng thành công",
                        savedOrder,
                        HttpStatus.OK)
        );
    }

    // GET /orders
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Order>>> getAllOrders() {
        List<Order> orders = orderService.findAll();
        return ResponseEntity.ok(
                new ApiDataResponse<>(true,
                        "Lấy danh sách đơn hàng thành công",
                        orders,
                        HttpStatus.OK)
        );
    }
    @PostMapping
    public ResponseEntity<ApiDataResponse<OrderDetail>> createOrderDetail(@RequestBody CreateOrderDetailRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    new ApiDataResponse<>(false,
                            "Chỉ có thể thêm chi tiết khi đơn hàng đang ở trạng thái PENDING",
                            null,
                            HttpStatus.BAD_REQUEST)
            );
        }

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        OrderDetail detail1 = new OrderDetail();
        detail1.setOrder(order);
        detail1.setProduct(product);
        detail1.setQuantity(request.getQuantity());
        detail1.setPrice(product.getPrice());

        OrderDetail savedDetail = orderService.save(detail1);

        return ResponseEntity.ok(
                new ApiDataResponse<>(true,
                        "Thêm chi tiết đơn hàng thành công",
                        savedDetail,
                        HttpStatus.OK)
        );
    }

    // GET /order-details/by-order?orderId=1
    @GetMapping("/by-order")
    public ResponseEntity<ApiDataResponse<List<OrderDetail>>> getByOrderId(@RequestParam Long orderId) {
        List<OrderDetail> details = orderService.findByOrderId(orderId);
        return ResponseEntity.ok(
                new ApiDataResponse<>(true,
                        "Lấy chi tiết đơn hàng thành công",
                        details,
                        HttpStatus.OK)
        );
    }
}
