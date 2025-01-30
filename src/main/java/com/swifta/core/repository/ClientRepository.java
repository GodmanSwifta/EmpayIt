package com.swifta.core.repository;

import com.swifta.core.models.Client;
import com.swifta.core.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;
@NoRepositoryBean
public interface ClientRepository<T extends Client> extends JpaRepository<T, Long> {
    Optional<T> findByPhone(String phone);
    Optional<T> findByUserId(String userId);
}
