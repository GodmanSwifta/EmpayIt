package com.swifta.core.service;

import com.swifta.core.dto.MerchantDto;
import com.swifta.core.models.Merchant;

import java.util.List;
import java.util.Optional;

public interface MerchantService {
    Merchant save(Merchant merchant);
    Merchant findById(long id);
    List<Merchant> findAll();
    Merchant findByMerchantId(String merchantId);
}
