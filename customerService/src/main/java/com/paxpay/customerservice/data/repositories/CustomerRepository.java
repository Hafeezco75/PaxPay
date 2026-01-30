package com.paxpay.customerservice.data.repositories;

import com.paxpay.customerservice.data.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByUsername(String username);


    @Query("SELECT c FROM Customer c WHERE c.username = :identifier")
    Optional<Customer> findByIdentifier(@Param("identifier") String identifier);
}
