package com.rashmita.bankservice.service.impl;
import com.rashmita.bankservice.entity.Customer;
import com.rashmita.common.exception.NotFoundException;
import com.rashmita.bankservice.mapper.CustomerMapper;
import com.rashmita.bankservice.repository.CustomerRepository;
import com.rashmita.bankservice.service.CustomerService;
import com.rashmita.common.model.*;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerMapper customerMapper;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public ServerResponse createCustomer(CustomerRequest customerRequestDto) {
        customerMapper.saveCustomerDetails(customerRequestDto);
        return ResponseUtility.getSuccessfulServerResponse("Customer Created Successfully");
    }

    @Override
    public ServerResponse updateCustomer(CustomerUpdateRequest customerUpdateRequest) {
       customerMapper.updateCustomerDetails(customerUpdateRequest);
       return ResponseUtility.getSuccessfulServerResponse("Customer Updated Successfully");
    }

    @Override
    public ServerResponse deleteCustomer(CustomerIdRequest customerIdRequest) {
      customerMapper.deleteCustomer(customerIdRequest);
      return ResponseUtility.getSuccessfulServerResponse("Customer Deleted Successfully");
    }

    @Override
    public ServerResponse getCustomerById(CustomerIdRequest customerIdRequest) throws NotFoundException {
    customerMapper.getDetailsById(customerIdRequest);
    return  ResponseUtility.getSuccessfulServerResponse("Customer Details fetched Successfully");
    }

    @Override
    public ServerResponse getAllCustomers(Pageable pageable) {
        Page<Customer> customerPage = customerRepository.findAll(pageable);
        List<CustomerResponse> customerResponseDtos = customerPage.stream()
                .map(Customer -> modelMapper.map(Customer, CustomerResponse.class))
                .collect(Collectors.toList());

        return ResponseUtility.getSuccessfulServerResponse(
                new PagingResponse<>(
                        customerResponseDtos,
                        customerPage.getTotalPages(),
                        customerPage.getTotalElements(),
                        customerPage.getSize(),
                        customerPage.getNumber(),
                        customerPage.isEmpty()
                ), "All Customer Found");
    }

    @Override
    public ServerResponse blockCustomer(CustomerIdRequest customerIdRequest) {
        customerMapper.blockCustomer(customerIdRequest);
        return ResponseUtility.getSuccessfulServerResponse("Customer Blocked Successfully");
    }

    @Override
    public ServerResponse unblockCustomer(CustomerIdRequest customerIdRequest) {
        customerMapper.unBlockCustomer(customerIdRequest);
        return ResponseUtility.getSuccessfulServerResponse("Customer unBlocked Successfully");
    }
}

