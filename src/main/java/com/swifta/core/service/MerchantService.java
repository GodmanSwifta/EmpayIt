package com.swifta.core.service;

import com.swifta.core.dto.MerchantDto;
import com.swifta.core.models.Merchant;
import com.swifta.core.request.MerchantRequest;

import java.util.List;

public interface MerchantService {
    MerchantDto createMerchant(MerchantRequest merchantRequest);
    MerchantDto findById(long id);
    List<MerchantDto> findAll();
    MerchantDto findByMerchantId(String merchantId);

    Merchant getByMerchantId(String merchantId);

    MerchantDto update(String id, MerchantRequest merchantRequest);

    String generateMerchantId();

//    MerchantDto createMerchant(MerchantRequest merchantRequest);
}
