package com.swifta.core.service;

import com.swifta.core.dto.MerchantUserDto;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.request.AuthUserRequest;
import com.swifta.core.responses.MerchantUserResponse;

import java.util.List;

public interface MerchantUserService extends ShareUserDetailsService {
//    MerchantUserDto save(MerchantUserDto merchantUserDto);
//    SharedUserDetails findById(long id);

//    SharedUserDetails findByUserId(String userId);

    //    List<MerchantUserDto> findAll();

    MerchantUserDto findByMerchantUserId(String id);

    List<MerchantUserResponse> findByMerchantId(String merchantId);

    SharedUserDetails createMerchantUser(AuthUserRequest authUserRequest);

    String generateMerchantUserId();

    MerchantUserDto update(String userId, MerchantUserDto user);
//    List<MerchantUserDto> findByMerchantId(String merchantId);

//    MerchantUserDto update(String id, MerchantUserDto merchantUserDto);
}
