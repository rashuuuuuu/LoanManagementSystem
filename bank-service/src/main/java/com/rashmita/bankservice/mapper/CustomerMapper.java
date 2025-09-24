package com.rashmita.bankservice.mapper;
import com.rashmita.common.constants.StatusConstants;
import com.rashmita.bankservice.entity.Customer;
import com.rashmita.common.exception.NotFoundException;
import com.rashmita.bankservice.repository.CustomerRepository;
import com.rashmita.common.model.CustomerIdRequest;
import com.rashmita.common.model.CustomerRequest;
import com.rashmita.common.model.CustomerResponse;
import com.rashmita.common.model.CustomerUpdateRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerMapper {
    /**
     * rashmita subedi
     */
    @Autowired
    private final ModelMapper modelMapper;
    private final CustomerRepository customerRepository;

    public Customer saveCustomerDetails(CustomerRequest customerRequest) {
        Customer customer=new Customer();
        customer.setCode(UUID.randomUUID().toString());
        customer.setPassword(customerRequest.getPassword());
        customer.setUsername(customerRequest.getUserName());
        customer.setEmail(customerRequest.getEmail());
        customer.setMobile(customerRequest.getMobile());
        customer.setFirstName(customerRequest.getFirstName());
        customer.setLastName(customerRequest.getLastName());
        customer.setGender(customerRequest.getGender());
        customer.setStatus(StatusConstants.CREATED);
        return customerRepository.save(customer);
    }

    public Customer updateCustomerDetails(CustomerUpdateRequest customerUpdateRequest) {

        String email = customerUpdateRequest.getEmail();
        Customer customer = customerRepository.getByEmail(email);
        if (customerUpdateRequest.getEmail() != null) {
            customer.setMobile(customerUpdateRequest.getMobile());
            customer.setFirstName(customerUpdateRequest.getFirstName());
            customer.setLastName(customerUpdateRequest.getLastName());
            customer.setGender(customerUpdateRequest.getGender());
            customer.setStatus(StatusConstants.UPDATED);
        }
        return customerRepository.save(customer);
    }

    public CustomerResponse getDetailsById(CustomerIdRequest customerIdRequest) throws NotFoundException {

        Customer customer = customerRepository.getCustomerDetailsById(customerIdRequest)
                .orElseThrow(() -> new NotFoundException("customer not found"));

        if (customer.getStatus() == StatusConstants.DELETED || customer.getEmail() == null) {
            throw new NotFoundException("customer is inactive or email");
        }

        return modelMapper.map(customer, CustomerResponse.class);
    }

//    public BankResponse getByEmail(BankNameRequest bankNameRequest) throws NotFoundException {
//        Bank bank = bankRepository.getBankDetailsByBankNameIgnoreCase(String.valueOf(bankNameRequest))
//                .orElseThrow(() -> new NotFoundException("Bank not found"));
//
//        if (bank.getStatus() == StatusConstants.DELETED || bank.getBankCode() == null) {
//            throw new NotFoundException("Bank is inactive or missing bank code");
//        }
//        return modelMapper.map(bank, BankResponse.class);
//    }

    public void deleteCustomer(CustomerIdRequest customerIdRequest) {
        Optional<Customer> customerOptional = customerRepository.findById(customerIdRequest.getCustomerId());

        if (customerOptional.isPresent()) {
           Customer foundCustomer = customerOptional.get();
            foundCustomer.setStatus(StatusConstants.DELETED);
            customerRepository.save(foundCustomer);
        } else {
            System.out.println("customer does not exist");
        }
    }

    public void blockCustomer(CustomerIdRequest customerIdRequest) {
        Optional<Customer> customerOptional = customerRepository.findById(customerIdRequest.getCustomerId());
        if(customerOptional.isPresent()) {
            if(customerOptional.get().getStatus() != StatusConstants.DELETED) {
                Customer foundCustomer = customerOptional.get();
                foundCustomer.setStatus(StatusConstants.BLOCKED);
            }}
            else{
                System.out.println("customer does not exist");
            }
        }

    public void unBlockCustomer(CustomerIdRequest customerIdRequest) {
        Optional<Customer> customerOptional = customerRepository.findById(customerIdRequest.getCustomerId());
        if(customerOptional.isPresent()) {
            if(customerOptional.get().getStatus() == StatusConstants.BLOCKED) {
                Customer foundCustomer = customerOptional.get();
                foundCustomer.setStatus(StatusConstants.UNBLOCKED);
            }}
            else{
                System.out.println("Only blocked Customer can be unblocked");
            }
        }
    }
