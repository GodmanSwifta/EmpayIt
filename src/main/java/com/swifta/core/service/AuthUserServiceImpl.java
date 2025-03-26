package com.swifta.core.service;

import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.AuthUser;
import com.swifta.core.repository.AuthUserRepository;
import com.swifta.core.repository.AuthUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class AuthUserServiceImpl implements AuthUserService{

    private final AuthUserRepository authUserRepository;
    @Override
    public AuthUserDto save(AuthUserDto authUserDto) {
        AuthUser authUser = authUserRepository.save(AuthUserDto.toAuthUser(authUserDto));
        return new AuthUserDto(authUser);
    }

    @Override
    public AuthUserDto findById(long id) {
        AuthUser authUser = authUserRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("AuthUser", "id", id));
        return new AuthUserDto(authUser);
    }

    @Override
    public AuthUserDto findByEmail(String email) {
//        AuthUser authUser = authUserRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("AuthUser", "id", email));
        AuthUser authUser = authUserRepository.findByEmail(email).orElse(null);
        return new AuthUserDto(authUser);
    }

    @Override
    public List<AuthUserDto> findAll() {
        List<AuthUser> authUserList = authUserRepository.findAll();
        List<AuthUserDto> authUserDtoList = new ArrayList<>();
        authUserList.stream().forEach(x -> {
            authUserDtoList.add(new AuthUserDto(x));
        });
        return authUserDtoList;
    }

    @Override
    public AuthUserDto findByUserId(String authUserId) {
        AuthUser authUser = authUserRepository.findByUserId(authUserId).orElseThrow(() -> new ResourceNotFoundException("AuthUser", "authUserId", authUserId));
        return new AuthUserDto(authUser);
    }

    @Override
    public AuthUserDto update(String authUserId, AuthUserDto authUserDto) {
        AuthUserDto authUserDtoExist = findByUserId(authUserId);
        authUserDto.setId(authUserDtoExist.getId());
        return save(authUserDto);

    }

    @Override
    public String generateUserId() {
        return IdConfig.generateAuthUserId();
    }
}
