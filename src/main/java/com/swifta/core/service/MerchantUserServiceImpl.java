package com.swifta.core.service;

import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.dto.MerchantUserDto;
import com.swifta.core.dto.MerchantUserDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.*;
import com.swifta.core.repository.AuthUserRepository;
import com.swifta.core.repository.MerchantRepository;
import com.swifta.core.repository.MerchantUserRepository;
import com.swifta.core.ro.AuthUserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class MerchantUserServiceImpl implements MerchantUserService{

    private final MerchantUserRepository merchantUserRepository;
//    private final AuthUserService authUserService;
//    private final RoleService roleService;
    private final MerchantService merchantService;

    private static MerchantUserService merchantUserService;
    private static RoleService roleService;
    private static AuthUserService authUserService;
//    @Override
//    public MerchantUserDto save(MerchantUserDto merchantUserDto) {
//        AuthUserDto authUserDto = merchantUserDto.getAuthUser();
//        authUserDto = authUserService.save(authUserDto);
//        merchantUserDto.setAuthUser(authUserDto);
//        MerchantUser merchantUser = MerchantUserDto.toMerchantUser(merchantUserDto);
//
//        Role role = roleService.findByName(merchantUserDto.getRoleName());
//        merchantUser.setRole(role);
//
//        MerchantDto merchantDto = merchantService.findByMerchantId(merchantUserDto.getMerchantId());
//        merchantUser.setMerchant(MerchantDto.toMerchant(merchantDto));
//
//        merchantUser = merchantUserRepository.save(merchantUser);
//        return new MerchantUserDto(merchantUser);
//    }

//    @Override
//    public SharedUserDetails findById(long id) {
//        return merchantUserRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Merchant", "id", id));
//    }

//    @Override
//    public SharedUserDetails findByUserId(String userId) {
//        return merchantUserRepository.findByUserId(userId).orElseThrow(() -> new ResourceNotFoundException("Merchant", "userId", userId));
//    }

    @Override
    public SharedUserDetails findById(String id) {
        return merchantUserRepository.findByUserId(id)
                .orElseThrow(() -> new ResourceNotFoundException("MerchantUser", "userId", id));
    }

    @Override
    public <T extends SharedUserDetails> SharedUserDetails save(T user) {
        return merchantUserRepository.save((MerchantUser) user);
    }

    @Override
    public List<SharedUserDetails> findByMerchantId(String merchantId) {
        MerchantDto merchantDto = merchantService.findByMerchantId(merchantId);
        List<MerchantUser> merchantUserList = merchantUserRepository.findByMerchant(MerchantDto.toMerchant(merchantDto));
        List<SharedUserDetails> merchantUserDtoList = new ArrayList<>();
        merchantUserList.stream().forEach(x -> {
            merchantUserDtoList.add(x);
        });
        return merchantUserDtoList;
    }

    @Override
    public SharedUserDetails createMerchantUser(AuthUserRequest authUserRequest) {
        MerchantUser merchantUser = null;
        MerchantUserDto merchantUserDto = null;
        AuthUserDto authUserDto = authUserService.findByEmail(authUserRequest.getEmail());
        if(authUserDto != null) {
            merchantUserDto = new MerchantUserDto(authUserDto);
        } else {
            authUserDto = new AuthUserDto(authUserRequest);
            authUserDto.setUserId(authUserService.generateUserId());
            authUserDto = authUserService.save(authUserDto);
            merchantUserDto = new MerchantUserDto(authUserDto);
        }
        merchantUser = MerchantUserDto.toMerchantUser(merchantUserDto);
        merchantUser.setRole(roleService.findByName(merchantUserDto.getRoleName()));
        merchantUser.setMerchant(MerchantDto.toMerchant(merchantService.findByMerchantId(merchantUserDto.getMerchantId())));
        SharedUserDetails sharedUserDetails = merchantUserService.save(merchantUser);
        return sharedUserDetails;
    }

//    @Override
//    public List<MerchantUserDto> findByMerchantId(String merchantId) {
//        List<MerchantUser> merchantUserList = merchantUserRepository.findByMerchantId(merchantId);
//        List<MerchantUserDto> merchantUserDtoList = new ArrayList<>();
//        merchantUserList.stream().forEach(x -> {
//            merchantUserDtoList.add(new MerchantUserDto(x));
//        });
//        return merchantUserDtoList;
//    }

//    @Override
//    public MerchantUserDto update(String userId, MerchantUserDto merchantUserDto) {
//        MerchantUserDto merchantDtoExist = findByUserId(userId);
//        merchantUserDto.setId(merchantDtoExist.getId());
//        return save(merchantUserDto);
//
//    }

    @Override
    public <T extends SharedUserDetails> SharedUserDetails update(String userId, T user) {
        SharedUserDetails sharedUserDetails = findById(userId);
        ((MerchantUser)user).setId(((MerchantUser)sharedUserDetails).getId());
        return save(user);

    }

    @Override
    public SharedUserDetails findByAuthUser(AuthUser authUser) {
        return Optional.ofNullable(authUser.getMerchantUser())
                .orElseThrow(() -> new ResourceNotFoundException("MerchantUser", "authUser", authUser.getId()));
    }

    @Override
    public boolean isUserEmpty() {
        return merchantUserRepository.count() == 0;
    }
}
