package com.ujjwal.account_service.controller;

import com.ujjwal.account_service.dto.request.CustomerCreateRequest;
import com.ujjwal.account_service.dto.request.CustomerUpdateRequest;
import com.ujjwal.account_service.dto.response.CustomerResponse;
import com.ujjwal.account_service.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@Validated
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerCreateRequest request){
        CustomerResponse createdCustomer = customerService.createCustomer(request);

        // Dynamically constructs the complete resource URI (e.g., http://localhost:8080/api/customers/{id})
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest() // Takes the base URL of the current incoming request
                .path("/{id}") // Appends path variable placeholder for the new resource ID
                .buildAndExpand(createdCustomer.getId()) // Replaces placeholder with actual ID of newly created customer
                .toUri(); // Converts string target path into a java.net.URI object

        return ResponseEntity
                .created(location) // Sets HTTP response status code to 201 Created and attaches Location URI header
                .body(createdCustomer); // Appends created customer object as payload in response body
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id){
        CustomerResponse customer = customerService.getCustomerById(id);
        return ResponseEntity.ok(customer);
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAllCustomers(){
        List<CustomerResponse> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long id, @Valid @RequestBody CustomerUpdateRequest request){
        CustomerResponse updatedCustomer = customerService.updateCustomer(id, request);
        return ResponseEntity.ok(updatedCustomer);
    }

}
