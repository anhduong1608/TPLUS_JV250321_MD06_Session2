package edu.controller;

import edu.model.dto.request.UpdateCustomerStatusRequest;
import edu.model.dto.response.ApiDataResponse;
import edu.model.entity.Customer;
import edu.service.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Customer>>> getAllCustomers() {
        ApiDataResponse<List<Customer>> response = new ApiDataResponse<>(
                true,
                "lay danh sach thanh cong",
                customerService.findAll(),
                HttpStatus.OK
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Customer>> addCustomer(@RequestBody Customer customer) {
        ApiDataResponse<Customer> response = new ApiDataResponse<>(
                true,
                "them moi thanh cong",
                customerService.save(customer),
                HttpStatus.CREATED
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Customer>> getCustomer(@PathVariable long id) {
        return customerService.findById(id).map(c -> ResponseEntity.status(HttpStatus.OK).body(
                new ApiDataResponse<Customer>(
                        true,
                        "lay doi tuong thanh cong",
                        c,
                        HttpStatus.OK
                )
        )).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiDataResponse<>(false,
                "khong tim thay doi tuong",
                null,
                HttpStatus.NOT_FOUND)

        ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Customer>> updateCustomer(@RequestBody Customer customer, @PathVariable long id) {
        return customerService.findById(id).map(
                c -> {
                    c.setFullname(customer.getFullname());
                    c.setEmail(customer.getEmail());
                    c.setPhone(customer.getPhone());
                    c.setAddress(customer.getAddress());
                    c.setDateOfBirth(customer.getDateOfBirth());
                    c.setStatus(customer.getStatus());
                    Customer update = customerService.save(c);
                    ApiDataResponse<Customer> response = new ApiDataResponse<>(
                            true,
                            "update thanh cong",
                            update,
                            HttpStatus.OK
                    );
                    return ResponseEntity.status(HttpStatus.OK).body(response);

                }
        ).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiDataResponse<>(
                        false,
                        "cap nhat khong thanh cong",
                        null,
                        HttpStatus.NOT_FOUND
                )
        ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Void>> deleteCustomer(@PathVariable long id) {
        customerService.delete(id);

        ApiDataResponse<Void> response = new ApiDataResponse<>(
                true,
                "xoa thanh cong",
                null,
                HttpStatus.OK
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiDataResponse<Customer>> updateStatus(@RequestBody UpdateCustomerStatusRequest request, @PathVariable long id) {
        return customerService.updateStatus(id, request.getStatus()).map(c -> ResponseEntity.status(HttpStatus.OK).body(
                new ApiDataResponse<>(
                        true,
                        "update thanh cong",
                        c,
                        HttpStatus.OK
                )
        )).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiDataResponse<>(
                        false,
                        "update that bai",
                        null,
                        HttpStatus.NOT_FOUND

                )
        ));
    }
}
