package com.swifta.core.service;

import com.swifta.core.dto.MerchantDto;
import com.swifta.core.models.Merchant;

import java.util.List;

public interface MerchantService {
    MerchantDto createMerchant(MerchantDto merchantDto);
    MerchantDto findById(long id);
    List<MerchantDto> findAll();
    MerchantDto findByMerchantId(String merchantId);

    Merchant getByMerchantId(String merchantId);

    MerchantDto update(String id, MerchantDto merchantDto);
}
