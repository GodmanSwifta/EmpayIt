package com.swifta.core.repository;

import com.swifta.core.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface CustomerRepository extends ClientRepository<Customer> {

}
