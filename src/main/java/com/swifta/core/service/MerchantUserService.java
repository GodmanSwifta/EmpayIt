package com.swifta.core.service;

import com.swifta.core.dto.MerchantDto;
import com.swifta.core.dto.MerchantUserDto;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.ro.AuthUserRequest;

import java.util.List;

public interface MerchantUserService extends ShareUserDetailsService {
//    MerchantUserDto save(MerchantUserDto merchantUserDto);
//    SharedUserDetails findById(long id);

//    SharedUserDetails findByUserId(String userId);

    //    List<MerchantUserDto> findAll();

    List<SharedUserDetails> findByMerchantId(String merchantId);

    SharedUserDetails createMerchantUser(AuthUserRequest authUserRequest);

    String generateMerchantUserId();
//    List<MerchantUserDto> findByMerchantId(String merchantId);

//    MerchantUserDto update(String id, MerchantUserDto merchantUserDto);
}
