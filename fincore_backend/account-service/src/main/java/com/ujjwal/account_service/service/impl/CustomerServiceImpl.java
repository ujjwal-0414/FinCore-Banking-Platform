package com.ujjwal.account_service.service.impl;

import com.ujjwal.account_service.dto.request.CustomerCreateRequest;
import com.ujjwal.account_service.dto.request.CustomerUpdateRequest;
import com.ujjwal.account_service.dto.response.CustomerResponse;
import com.ujjwal.account_service.entity.Customer;
import com.ujjwal.account_service.exception.CustomerConflictException;
import com.ujjwal.account_service.exception.CustomerNotFoundException;
import com.ujjwal.account_service.mapper.CustomerMapper;
import com.ujjwal.account_service.repository.CustomerRepository;
import com.ujjwal.account_service.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    // this is constructor injection makes the dependency explicit and allows the field to be final,therefore not used @Autowired(used with field dependency injection) here
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    @Transactional
    public CustomerResponse createCustomer(CustomerCreateRequest request){

        if (customerRepository.existsByEmailIgnoreCase(request.getEmail())) {
            throw new CustomerConflictException(
                    "Email is already registered"
            );
        }

        if (customerRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new CustomerConflictException(
                    "Phone number is already registered"
            );
        }

        Customer customer = customerMapper.toEntity(request);
        Customer savedCustomer = customerRepository.save(customer);

        return customerMapper.toResponse(savedCustomer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getCustomerById(Long id){
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public CustomerResponse updateCustomer(Long id, CustomerUpdateRequest request){

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        if (customerRepository.existsByEmailIgnoreCaseAndIdNot(
                request.getEmail(), id)) {
            throw new CustomerConflictException(
                    "Email is already registered by another customer"
            );
        }

        if (customerRepository.existsByPhoneNumberAndIdNot(
                request.getPhoneNumber(), id)) {
            throw new CustomerConflictException(
                    "Phone number is already registered by another customer"
            );
        }

        customerMapper.updateEntity(request,existingCustomer);
        Customer updatedCustomer = customerRepository.save(existingCustomer);
        return customerMapper.toResponse(updatedCustomer);

    }

}
