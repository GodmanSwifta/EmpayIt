package com.swifta.core.service;

import com.swifta.core.dto.AuthUserDto;
import com.swifta.core.dto.MerchantUserDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.MerchantUser;
import com.swifta.core.models.SharedUserDetails;
import com.swifta.core.repository.MerchantUserRepository;
import com.swifta.core.request.AuthUserRequest;
import com.swifta.core.responses.MerchantUserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service("MERCHANT")
public class MerchantUserServiceImpl implements MerchantUserService {

    private final MerchantUserRepository merchantUserRepository;
//    private final AuthUserService authUserService;
//    private final RoleService roleService;

    private final MerchantService merchantService;
    private final RoleService roleService;
    private final AuthUserService authUserService;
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
    public MerchantUserDto findByMerchantUserId(String id) {
        MerchantUser merchantUser = merchantUserRepository.findByUserId(id)
                .orElseThrow(() -> new ResourceNotFoundException("MerchantUser", "userId", id));
        return new MerchantUserDto(merchantUser);
    }

    @Override
    public <T extends SharedUserDetails> SharedUserDetails save(T user) {
        return merchantUserRepository.save((MerchantUser) user);
    }

//    @Override
//    public List<MerchantUserDto> findByMerchantId(String merchantId) {
//        List<MerchantUser> merchantUserList = merchantUserRepository.findByMerchant_MerchantId(merchantId);
//        List<MerchantUserDto> merchantUserDtoList = new ArrayList<>();
//        merchantUserList.stream().forEach(x -> {
//            merchantUserDtoList.add(new MerchantUserDto(x));
//        });
//        return merchantUserDtoList;
//    }

    @Override
    public List<MerchantUserResponse> findByMerchantId(String merchantId) {
        List<MerchantUser> merchantUserList = merchantUserRepository.findByMerchant_MerchantId(merchantId);
        List<MerchantUserResponse> merchantUserResponseList = new ArrayList<>();
        merchantUserList.stream().forEach(x -> {
            merchantUserResponseList.add(new MerchantUserResponse(x));
        });
        return merchantUserResponseList;
    }

    @Override
    public SharedUserDetails createMerchantUser(AuthUserRequest authUserRequest) {
        MerchantUser merchantUser = null;
        MerchantUserDto merchantUserDto = null;
        AuthUserDto authUserDto = authUserService.findByEmail(authUserRequest.getEmail());
        if (authUserDto != null) {
            merchantUserDto = new MerchantUserDto(authUserDto);
        } else {
            authUserDto = new AuthUserDto(authUserRequest);
            authUserDto.setUserId(authUserService.generateUserId());
            authUserDto = authUserService.save(authUserDto);
            merchantUserDto = new MerchantUserDto(authUserDto);
        }
        merchantUser = MerchantUserDto.toMerchantUser(merchantUserDto);
        merchantUser.setRole(roleService.findByName(merchantUserDto.getRoleId()));
        merchantUser.setMerchant(merchantService.getByMerchantId(authUserRequest.getMerchantId()));
        merchantUser.setCreatedAt(LocalDateTime.now());
        merchantUser.setUpdatedAt(LocalDateTime.now());
        merchantUser.setUserId(generateMerchantUserId());
        merchantUser.setActive(true);
        //TODO: After implementing Authentication
//        merchantUser.setCreator(getLoggedInUser());
        SharedUserDetails sharedUserDetails = save(merchantUser);
        return sharedUserDetails;
    }

    @Override
    public String generateMerchantUserId() {
        return IdConfig.generateMerchantUserId();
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
        MerchantUser merchantUserExist = (MerchantUser) findById(userId);
        AuthUserDto authUserDto = authUserService.update(merchantUserExist.getAuthUser().getUserId(), new AuthUserDto(user.getAuthUser()));
        AuthUser authUser = AuthUserDto.toAuthUser(authUserDto);
        merchantUserExist.setAuthUser(authUser);
        return merchantUserExist;
    }

    @Override
    public MerchantUserDto update(String userId, MerchantUserDto user) {
        MerchantUser merchantUserExist = (MerchantUser) findById(userId);
        MerchantUserDto merchantUserDto = new MerchantUserDto(merchantUserExist);
        AuthUserDto authUserDto = authUserService.update(merchantUserExist.getAuthUser().getUserId(), user.getAuthUser());
        merchantUserDto.setAuthUser(authUserDto);
        return merchantUserDto;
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

    private String getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        if(authUserService.findByEmail(userEmail) == null)
            throw new ResourceNotFoundException("AuthUser", "id", "email");
        return userEmail;
    }
}
