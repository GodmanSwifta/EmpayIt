package com.swifta.core.service;

import com.swifta.core.dto.MerchantDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.Merchant;
import com.swifta.core.repository.MerchantRepository;
import com.swifta.core.request.MerchantRequest;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class MerchantServiceImpl implements MerchantService {

    private final MerchantRepository merchantRepository;

//    @Override
//    public MerchantDto createMerchant(MerchantDto merchantDto) {
//        Merchant merchant = save(MerchantDto.toMerchant(merchantDto));
//        if (StringUtils.isEmpty(merchantDto.getMerchantId())) {
//            merchant.setMerchantId(IdConfig.generateMerchantId());
//        }
//        return new MerchantDto(merchant);
//    }

    @Override
    public MerchantDto createMerchant(MerchantRequest merchantRequest) {
        MerchantDto merchantDto = new MerchantDto(merchantRequest);
        Merchant merchant = MerchantDto.toMerchant(merchantDto);
        merchant.setCreatedAt(LocalDateTime.now());
        merchant.setUpdatedAt(LocalDateTime.now());
        merchant.setMerchantId(merchantRequest.getMerchantId());
        merchant.setActive(true);
        if (StringUtils.isEmpty(merchantRequest.getMerchantId())) {
            merchant.setMerchantId(generateMerchantId());
        }
        merchant = save(merchant);
        return new MerchantDto(merchant);
    }

    private Merchant save(Merchant merchant) {
        return merchantRepository.save(merchant);
    }

    @Override
    public MerchantDto findById(long id) {
        Merchant merchant = merchantRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Merchant", "id", id));
        return new MerchantDto(merchant);
    }

    @Override
    public List<MerchantDto> findAll() {
        List<Merchant> merchantList = merchantRepository.findAll();
        List<MerchantDto> merchantDtoList = new ArrayList<>();
        merchantList.stream().forEach(x -> {
            merchantDtoList.add(new MerchantDto(x));
        });
        return merchantDtoList;
    }

    @Override
    public MerchantDto findByMerchantId(String merchantId) {
        return new MerchantDto(getByMerchantId(merchantId));
    }

    @Override
    public Merchant getByMerchantId(String merchantId) {
        return merchantRepository.findByMerchantId(merchantId)
                .orElseThrow(() -> new ResourceNotFoundException("Merchant", "merchantId", merchantId));
    }


    @Override
    public MerchantDto update(String merchantId, MerchantRequest merchantRequest) {
        MerchantDto merchantDto = findByMerchantId(merchantId);

        merchantDto.setName(merchantRequest.getName()==null || merchantRequest.getName().isEmpty() ? merchantDto.getName() : merchantRequest.getName());
        merchantDto.setEmail(merchantRequest.getEmail()==null || merchantRequest.getEmail().isEmpty() ? merchantDto.getEmail() : merchantRequest.getEmail());
        merchantDto.setPhone(merchantRequest.getPhone()==null || merchantRequest.getPhone().isEmpty() ? merchantDto.getPhone() : merchantRequest.getPhone());
//        merchantDto.setActive(merchantRequest.getName()==null || merchantRequest.getName().isEmpty() ? merchantDto.getName() : merchantRequest.getName());
        Merchant merchant = MerchantDto.toMerchant(merchantDto);
        merchant.setUpdatedAt(LocalDateTime.now());
        merchant = save(merchant);
        return new MerchantDto(merchant);

//        Merchant merchant = getByMerchantId(merchantId);
//        if (StringUtils.isNotEmpty(merchantDto.getName())) {
//            merchant.setName(merchantDto.getName());
//        }
//        if (StringUtils.isNotEmpty(merchantDto.getEmail())) {
//            merchant.setEmail(merchantDto.getEmail());
//        }
//        return new MerchantDto(save(merchant));

    }

    @Override
    public String generateMerchantId() {
        return IdConfig.generateMerchantId();
    }
}
