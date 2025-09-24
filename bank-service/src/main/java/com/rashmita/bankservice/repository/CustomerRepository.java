package com.rashmita.bankservice.repository;

import com.rashmita.bankservice.entity.Customer;
import com.rashmita.common.model.CustomerIdRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Customer getByEmail(String email);

    Optional<Customer> getCustomerDetailsById(CustomerIdRequest customerIdRequest);
}
