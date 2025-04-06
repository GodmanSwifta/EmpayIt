package com.swifta.core.repository;

import com.swifta.core.models.Merchant;
import com.swifta.core.models.MerchantUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MerchantUserRepository extends JpaRepository<MerchantUser, Long> {
    List<MerchantUser> findByMerchant_MerchantId(String merchant);

    Optional<MerchantUser> findByUserId(String userId);
}
