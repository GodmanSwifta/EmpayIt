package com.swifta.core.service;

import com.swifta.core.dto.AuthUserDto;

import java.util.List;

public interface AuthUserService {
    AuthUserDto save(AuthUserDto authUserDto);
    AuthUserDto findById(long id);
    List<AuthUserDto> findAll();
    AuthUserDto findByUserId(String merchantId);

    AuthUserDto update(String id, AuthUserDto authUserDto);
}
